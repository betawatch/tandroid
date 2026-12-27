// default package

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class eh1 implements eke {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eh1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // eke
    public final void run() {
        switch (this.a) {
            case 0:
                ((n95) ((ta7) this.b).b).d((o95) this.c);
                return;
            case 1:
                ((rj3) this.b).b((qj3) this.c, true);
                return;
            case 2:
                lf4 lf4Var = (lf4) this.b;
                if (((hi3) this.c) == lf4Var.e) {
                    lf4Var.y++;
                    lf4Var.v();
                    return;
                }
                return;
            case 3:
                jq4 jq4Var = (jq4) this.b;
                yzb yzbVar = (yzb) this.c;
                if (jq4Var.o != null || Objects.equals(jq4Var.z, yzbVar)) {
                    return;
                }
                yzb yzbVar2 = jq4Var.z;
                if (yzbVar2 != null && (yzbVar == null || !yzbVar2.a.equals(yzbVar.a))) {
                    Executor executor = jq4Var.i;
                    EGLDisplay eGLDisplay = jq4Var.d;
                    if (jq4Var.B != null) {
                        try {
                            try {
                                try {
                                    hi3 hi3Var = jq4Var.s;
                                    if (hi3Var != null) {
                                        hi3Var.release();
                                        jq4Var.s = null;
                                    }
                                    ylf.m(eGLDisplay, jq4Var.e, jq4Var.f, 1, 1);
                                    ylf.l(eGLDisplay, jq4Var.B);
                                } catch (ake e) {
                                    executor.execute(new en4(jq4Var, e, (byte) 11));
                                }
                            } catch (q95 e2) {
                                executor.execute(new en4(jq4Var, e2, (byte) 10));
                            }
                        } finally {
                            jq4Var.B = null;
                        }
                    }
                }
                yzb yzbVar3 = jq4Var.z;
                jq4Var.y = (yzbVar3 != null && yzbVar != null && yzbVar3.b == yzbVar.b && yzbVar3.c == yzbVar.c && yzbVar3.d == yzbVar.d) ? false : true;
                jq4Var.z = yzbVar;
                return;
            case 4:
                wx6 wx6Var = (wx6) this.b;
                vvd vvdVar = (vvd) this.c;
                ((n95) wx6Var.d).c((h95) wx6Var.c, vvdVar.a, vvdVar.b);
                return;
            case 5:
                dod dodVar = (dod) this.b;
                o95 o95Var = (o95) this.c;
                yw7 yw7Var = dodVar.e;
                yw7Var.getClass();
                int i = o95Var.a;
                ylf.j();
                bx7 bx7Var = yw7Var.a;
                SparseArray sparseArray = bx7Var.j;
                String str = ghe.a;
                i4h.q(sparseArray.indexOfKey(i) >= 0);
                zw7 zw7Var = (zw7) sparseArray.get(i);
                zw7Var.a.a(zw7Var.b);
                sparseArray.remove(i);
                bx7Var.b();
                return;
            default:
                fke fkeVar = (fke) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (fkeVar.e) {
                    fkeVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
