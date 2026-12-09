// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ vo3 c;

    public /* synthetic */ no3(boolean z, vo3 vo3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = vo3Var;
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
                vo3 vo3Var = this.c;
                vo3[] vo3VarArr = DictationAsr.a;
                if (z3 == (vo3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(vo3Var.o);
                    vo3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((wo3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                vo3 vo3Var2 = this.c;
                DictationAsr.t().mkdirs();
                if (zp3.d() && (e = zp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = zp3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: to3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        vo3[] vo3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.w("silero_vad.onnx", zp3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int w = DictationAsr.w(vo3Var2.b(), zp3.f(a, vo3Var2.c), vo3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, w};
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
                vo3Var2.m = false;
                if (z6) {
                    xi7.e1().edit().putLong("tinyasr_checked_" + vo3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean B = DictationAsr.B(vo3Var2);
                synchronized (vo3Var2.p) {
                    if (B) {
                        Iterator it = vo3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.R((String) it.next());
                        }
                    }
                    vo3Var2.p.clear();
                }
                if (!B) {
                    bm.f3(new no3(z2 ? 1 : 0, vo3Var2, z ? 1 : 0));
                } else if (z5 || vo3Var2.f == 0) {
                    vo3Var2.l = true;
                    DictationAsr.e.execute(new ro3(vo3Var2, (byte) 1));
                }
                DictationAsr.p();
                return;
        }
    }
}
