// default package

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bf1 implements omf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bf1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // omf
    public final void run() {
        switch (this.a) {
            case 0:
                ((w05) ((yy6) this.b).b).d((x05) this.c);
                return;
            case 1:
                ((ce3) this.b).b((be3) this.c, true);
                return;
            case 2:
                d84 d84Var = (d84) this.b;
                if (((sc3) this.c) == d84Var.e) {
                    d84Var.y++;
                    d84Var.w();
                    return;
                }
                return;
            case 3:
                ji4 ji4Var = (ji4) this.b;
                pdb pdbVar = (pdb) this.c;
                if (ji4Var.o != null || Objects.equals(ji4Var.z, pdbVar)) {
                    return;
                }
                pdb pdbVar2 = ji4Var.z;
                if (pdbVar2 != null && (pdbVar == null || !pdbVar2.a.equals(pdbVar.a))) {
                    Executor executor = ji4Var.i;
                    EGLDisplay eGLDisplay = ji4Var.d;
                    if (ji4Var.B != null) {
                        try {
                            try {
                                sc3 sc3Var = ji4Var.s;
                                if (sc3Var != null) {
                                    sc3Var.release();
                                    ji4Var.s = null;
                                }
                                kng.m(eGLDisplay, ji4Var.e, ji4Var.f, 1, 1);
                                kng.l(eGLDisplay, ji4Var.B);
                            } catch (kmf e) {
                                executor.execute(new of4(ji4Var, e, (byte) 11));
                            } catch (z05 e2) {
                                executor.execute(new of4(ji4Var, e2, (byte) 10));
                            }
                        } finally {
                            ji4Var.B = null;
                        }
                    }
                }
                pdb pdbVar3 = ji4Var.z;
                ji4Var.y = (pdbVar3 != null && pdbVar != null && pdbVar3.b == pdbVar.b && pdbVar3.c == pdbVar.c && pdbVar3.d == pdbVar.d) ? false : true;
                ji4Var.z = pdbVar;
                return;
            case 4:
                hm6 hm6Var = (hm6) this.b;
                yye yyeVar = (yye) this.c;
                ((w05) hm6Var.d).c((q05) hm6Var.c, yyeVar.a, yyeVar.b);
                return;
            case 5:
                sre sreVar = (sre) this.b;
                x05 x05Var = (x05) this.c;
                fk7 fk7Var = sreVar.e;
                fk7Var.getClass();
                int i = x05Var.a;
                kng.j();
                ik7 ik7Var = fk7Var.a;
                SparseArray sparseArray = ik7Var.j;
                String str = ojf.a;
                d7i.q(sparseArray.indexOfKey(i) >= 0);
                gk7 gk7Var = (gk7) sparseArray.get(i);
                gk7Var.a.a(gk7Var.b);
                sparseArray.remove(i);
                ik7Var.b();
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
