// default package

import android.opengl.EGLDisplay;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ih1 implements nzc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ih1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // nzc
    public final void run() {
        switch (this.a) {
            case 0:
                ((r95) ((ma7) this.b).b).d((s95) this.c);
                return;
            case 1:
                ((yj3) this.b).b((xj3) this.c, true);
                return;
            case 2:
                qf4 qf4Var = (qf4) this.b;
                if (((oi3) this.c) == qf4Var.e) {
                    qf4Var.y++;
                    qf4Var.v();
                    return;
                }
                return;
            case 3:
                qq4 qq4Var = (qq4) this.b;
                yyb yybVar = (yyb) this.c;
                if (qq4Var.o != null || Objects.equals(qq4Var.z, yybVar)) {
                    return;
                }
                yyb yybVar2 = qq4Var.z;
                if (yybVar2 != null && (yybVar == null || !yybVar2.a.equals(yybVar.a))) {
                    Executor executor = qq4Var.i;
                    EGLDisplay eGLDisplay = qq4Var.d;
                    if (qq4Var.B != null) {
                        try {
                            try {
                                try {
                                    oi3 oi3Var = qq4Var.s;
                                    if (oi3Var != null) {
                                        oi3Var.release();
                                        qq4Var.s = null;
                                    }
                                    i1e.m(eGLDisplay, qq4Var.e, qq4Var.f, 1, 1);
                                    i1e.l(eGLDisplay, qq4Var.B);
                                } catch (u95 e) {
                                    executor.execute(new jn4(qq4Var, e, (byte) 10));
                                }
                            } catch (jzc e2) {
                                executor.execute(new jn4(qq4Var, e2, (byte) 11));
                            }
                        } finally {
                            qq4Var.B = null;
                        }
                    }
                }
                yyb yybVar3 = qq4Var.z;
                qq4Var.y = (yybVar3 != null && yybVar != null && yybVar3.b == yybVar.b && yybVar3.c == yybVar.c && yybVar3.d == yybVar.d) ? false : true;
                qq4Var.z = yybVar;
                return;
            case 4:
                rlc rlcVar = (rlc) this.b;
                gbc gbcVar = (gbc) this.c;
                ((r95) rlcVar.d).c((l95) rlcVar.c, gbcVar.a, gbcVar.b);
                return;
            case 5:
                s3c s3cVar = (s3c) this.b;
                s95 s95Var = (s95) this.c;
                ow7 ow7Var = s3cVar.e;
                ow7Var.getClass();
                int i = s95Var.a;
                i1e.j();
                rw7 rw7Var = ow7Var.a;
                SparseArray sparseArray = rw7Var.j;
                String str = swc.a;
                tjf.q(sparseArray.indexOfKey(i) >= 0);
                pw7 pw7Var = (pw7) sparseArray.get(i);
                pw7Var.a.a(pw7Var.b);
                sparseArray.remove(i);
                rw7Var.b();
                return;
            default:
                ozc ozcVar = (ozc) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                synchronized (ozcVar.e) {
                    ozcVar.g = false;
                }
                countDownLatch.countDown();
                return;
        }
    }
}
