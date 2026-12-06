// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ so3 c;

    public /* synthetic */ ko3(boolean z, so3 so3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = so3Var;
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
                so3 so3Var = this.c;
                so3[] so3VarArr = DictationAsr.a;
                if (z3 == (so3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(so3Var.o);
                    so3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((to3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                so3 so3Var2 = this.c;
                DictationAsr.t().mkdirs();
                if (wp3.d() && (e = wp3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = wp3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: qo3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        so3[] so3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.w("silero_vad.onnx", wp3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int w = DictationAsr.w(so3Var2.b(), wp3.f(a, so3Var2.c), so3Var2, z4);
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
                so3Var2.m = false;
                if (z6) {
                    qh7.e1().edit().putLong("tinyasr_checked_" + so3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean B = DictationAsr.B(so3Var2);
                synchronized (so3Var2.p) {
                    if (B) {
                        Iterator it = so3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.R((String) it.next());
                        }
                    }
                    so3Var2.p.clear();
                }
                if (!B) {
                    ul.e3(new ko3(z2 ? 1 : 0, so3Var2, z ? 1 : 0));
                } else if (z5 || so3Var2.f == 0) {
                    so3Var2.l = true;
                    DictationAsr.e.execute(new oo3(so3Var2, (byte) 1));
                }
                DictationAsr.p();
                return;
        }
    }
}
