// default package

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class hf1 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hf1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // omf
    public final void run() {
        switch (this.a) {
            case 0:
                ((s25) ((f17) this.b).b).d((t25) this.c);
                return;
            case 1:
                ((gf3) this.b).b((ff3) this.c, true);
                return;
            case 2:
                v94 v94Var = (v94) this.b;
                if (((wd3) this.c) == v94Var.e) {
                    v94Var.y++;
                    v94Var.v();
                    return;
                }
                return;
            case 3:
                dk4 dk4Var = (dk4) this.b;
                xib xibVar = (xib) this.c;
                if (dk4Var.o != null || Objects.equals(dk4Var.z, xibVar)) {
                    return;
                }
                xib xibVar2 = dk4Var.z;
                if (xibVar2 != null && (xibVar == null || !xibVar2.a.equals(xibVar.a))) {
                    Executor executor = dk4Var.i;
                    EGLDisplay eGLDisplay = dk4Var.d;
                    if (dk4Var.B != null) {
                        try {
                            try {
                                wd3 wd3Var = dk4Var.s;
                                if (wd3Var != null) {
                                    wd3Var.release();
                                    dk4Var.s = null;
                                }
                                wng.m(eGLDisplay, dk4Var.e, dk4Var.f, 1, 1);
                                wng.l(eGLDisplay, dk4Var.B);
                            } catch (kmf e) {
                                executor.execute(new hh4(dk4Var, e, (byte) 11));
                            } catch (v25 e2) {
                                executor.execute(new hh4(dk4Var, e2, (byte) 10));
                            }
                        } finally {
                            dk4Var.B = null;
                        }
                    }
                }
                xib xibVar3 = dk4Var.z;
                dk4Var.y = (xibVar3 != null && xibVar != null && xibVar3.b == xibVar.b && xibVar3.c == xibVar.c && xibVar3.d == xibVar.d) ? false : true;
                dk4Var.z = xibVar;
                return;
            case 4:
                mo6 mo6Var = (mo6) this.b;
                uye uyeVar = (uye) this.c;
                ((s25) mo6Var.d).c((m25) mo6Var.c, uyeVar.a, uyeVar.b);
                return;
            case 5:
                nre nreVar = (nre) this.b;
                t25 t25Var = (t25) this.c;
                um7 um7Var = nreVar.e;
                um7Var.getClass();
                int i = t25Var.a;
                wng.j();
                xm7 xm7Var = um7Var.a;
                SparseArray sparseArray = xm7Var.j;
                String str = pjf.a;
                a7i.q(sparseArray.indexOfKey(i) >= 0);
                vm7 vm7Var = (vm7) sparseArray.get(i);
                vm7Var.a.a(vm7Var.b);
                sparseArray.remove(i);
                xm7Var.b();
                return;
            default:
                pmf pmfVar = (pmf) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (pmfVar.e) {
                    pmfVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
