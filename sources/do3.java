// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ lo3 c;

    public /* synthetic */ do3(boolean z, lo3 lo3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = lo3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        CountDownLatch e;
        int i2 = 0;
        boolean z = false;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                boolean z3 = this.b;
                lo3 lo3Var = this.c;
                lo3[] lo3VarArr = DictationAsr.a;
                if (z3 == (lo3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(lo3Var.l);
                    lo3Var.l.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((mo3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                lo3 lo3Var2 = this.c;
                DictationAsr.s().mkdirs();
                if (qp3.d() && (e = qp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = qp3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: io3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        lo3[] lo3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.v("silero_vad.onnx", qp3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int v = DictationAsr.v(lo3Var2.b(), qp3.f(a, lo3Var2.c), lo3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, v};
                int i3 = 0;
                boolean z5 = false;
                boolean z6 = true;
                while (i3 < 2) {
                    int i4 = iArr[i3];
                    boolean z7 = z6;
                    if (i4 < 0) {
                        z7 = false;
                    }
                    if (i4 > 0) {
                        z5 = true;
                    }
                    i3++;
                    z6 = z7;
                    z5 = z5;
                }
                lo3Var2.j = false;
                if (z6) {
                    zg7.e1().edit().putLong("tinyasr_checked_" + lo3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean z8 = DictationAsr.z(lo3Var2);
                synchronized (lo3Var2.m) {
                    if (z8) {
                        Iterator it = lo3Var2.m.iterator();
                        while (it.hasNext()) {
                            DictationAsr.N((String) it.next());
                        }
                    }
                    lo3Var2.m.clear();
                }
                if (!z8) {
                    ol.d3(new do3(z2 ? 1 : 0, lo3Var2, z ? 1 : 0));
                } else if (z5 || lo3Var2.f == 0) {
                    lo3Var2.i = true;
                    DictationAsr.e.execute(new ho3(lo3Var2, (byte) 1));
                }
                DictationAsr.o();
                return;
        }
    }
}
