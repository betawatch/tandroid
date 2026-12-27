// default package

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh1 implements pie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dh1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // pie
    public final void run() {
        switch (this.a) {
            case 0:
                ((m95) ((fa7) this.b).b).d((n95) this.c);
                return;
            case 1:
                ((qj3) this.b).b((pj3) this.c, true);
                return;
            case 2:
                kf4 kf4Var = (kf4) this.b;
                if (((gi3) this.c) == kf4Var.e) {
                    kf4Var.y++;
                    kf4Var.v();
                    return;
                }
                return;
            case 3:
                iq4 iq4Var = (iq4) this.b;
                ryb rybVar = (ryb) this.c;
                if (iq4Var.o != null || Objects.equals(iq4Var.z, rybVar)) {
                    return;
                }
                ryb rybVar2 = iq4Var.z;
                if (rybVar2 != null && (rybVar == null || !rybVar2.a.equals(rybVar.a))) {
                    Executor executor = iq4Var.i;
                    EGLDisplay eGLDisplay = iq4Var.d;
                    if (iq4Var.B != null) {
                        try {
                            try {
                                gi3 gi3Var = iq4Var.s;
                                if (gi3Var != null) {
                                    gi3Var.release();
                                    iq4Var.s = null;
                                }
                                qkf.m(eGLDisplay, iq4Var.e, iq4Var.f, 1, 1);
                                qkf.l(eGLDisplay, iq4Var.B);
                            } catch (lie e) {
                                executor.execute(new dn4(iq4Var, e, (byte) 11));
                            } catch (p95 e2) {
                                executor.execute(new dn4(iq4Var, e2, (byte) 10));
                            }
                        } finally {
                            iq4Var.B = null;
                        }
                    }
                }
                ryb rybVar3 = iq4Var.z;
                iq4Var.y = (rybVar3 != null && rybVar != null && rybVar3.b == rybVar.b && rybVar3.c == rybVar.c && rybVar3.d == rybVar.d) ? false : true;
                iq4Var.z = rybVar;
                return;
            case 4:
                s4e s4eVar = (s4e) this.b;
                iud iudVar = (iud) this.c;
                ((m95) s4eVar.d).c((g95) s4eVar.c, iudVar.a, iudVar.b);
                return;
            case 5:
                umd umdVar = (umd) this.b;
                n95 n95Var = (n95) this.c;
                kw7 kw7Var = umdVar.e;
                kw7Var.getClass();
                int i = n95Var.a;
                qkf.j();
                nw7 nw7Var = kw7Var.a;
                SparseArray sparseArray = nw7Var.j;
                String str = ufe.a;
                v2h.q(sparseArray.indexOfKey(i) >= 0);
                lw7 lw7Var = (lw7) sparseArray.get(i);
                lw7Var.a.a(lw7Var.b);
                sparseArray.remove(i);
                nw7Var.b();
                return;
            default:
                qie qieVar = (qie) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (qieVar.e) {
                    qieVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
