// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ jp3 c;

    public /* synthetic */ ap3(boolean z, jp3 jp3Var, byte b) {
        this.a = b;
        this.b = z;
        this.c = jp3Var;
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
                jp3 jp3Var = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (z3 == (jp3Var.f != 0)) {
                    ArrayList arrayList = new ArrayList(jp3Var.o);
                    jp3Var.o.clear();
                    int size = arrayList.size();
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        ((kp3) obj).a(z3);
                    }
                    return;
                }
                return;
            default:
                final boolean z4 = this.b;
                jp3 jp3Var2 = this.c;
                DictationAsr.u().mkdirs();
                if (nq3.d() && (e = nq3.e()) != null) {
                    try {
                        e.await(20000L, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException unused) {
                    }
                }
                final ArrayList a = nq3.a();
                Future submit = DictationAsr.g.submit(new Callable() { // from class: wo3
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ArrayList arrayList2 = a;
                        boolean z5 = z4;
                        jp3[] jp3VarArr2 = DictationAsr.a;
                        return Integer.valueOf(DictationAsr.x("silero_vad.onnx", nq3.f(arrayList2, "silero-vad"), null, z5));
                    }
                });
                int x = DictationAsr.x(jp3Var2.b(), nq3.f(a, jp3Var2.c), jp3Var2, z4);
                try {
                    i = ((Integer) submit.get()).intValue();
                } catch (Exception unused2) {
                    i = -1;
                }
                int[] iArr = {i, x};
                boolean z5 = true;
                int i3 = 0;
                boolean z6 = false;
                while (i3 < 2) {
                    int i4 = iArr[i3];
                    boolean z7 = z5;
                    if (i4 < 0) {
                        z7 = false;
                    }
                    if (i4 > 0) {
                        z6 = true;
                    }
                    i3++;
                    z5 = z7;
                    z6 = z6;
                }
                jp3Var2.m = false;
                if (z5) {
                    lj7.e1().edit().putLong("tinyasr_checked_" + jp3Var2.a, System.currentTimeMillis()).apply();
                }
                boolean C = DictationAsr.C(jp3Var2);
                synchronized (jp3Var2.p) {
                    if (C) {
                        Iterator it = jp3Var2.p.iterator();
                        while (it.hasNext()) {
                            DictationAsr.U((String) it.next());
                        }
                    }
                    jp3Var2.p.clear();
                }
                if (!C) {
                    bm.f3(new ap3(z2 ? 1 : 0, jp3Var2, z ? 1 : 0));
                } else if (z6 || jp3Var2.f == 0) {
                    jp3Var2.l = true;
                    DictationAsr.e.execute(new xo3(jp3Var2, (byte) 0));
                }
                DictationAsr.p();
                return;
        }
    }
}
