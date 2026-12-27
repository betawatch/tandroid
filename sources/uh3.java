// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class uh3 implements mf4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public uh3() {
        this.a = (byte) 1;
        this.b = new nv7(syb.E, 16);
    }

    @Override // mf4
    public final mf4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (nv7) this.b;
        }
    }

    @Override // mf4
    public final int b(nf4 nf4Var, q41 q41Var) {
        switch (this.a) {
            case 0:
                return ((pg3) nf4Var).i(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((nv7) this.b).b(nf4Var, q41Var);
        }
    }

    @Override // mf4
    public final boolean c(nf4 nf4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((nv7) this.b).c(nf4Var);
        }
    }

    @Override // mf4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((nv7) this.b).d(j, j2);
                break;
        }
    }

    @Override // mf4
    public final List e() {
        switch (this.a) {
            case 0:
                vv4 vv4Var = t06.b;
                return tq9.e;
            default:
                return ((nv7) this.b).m;
        }
    }

    @Override // mf4
    public final void f(of4 of4Var) {
        byte b = this.a;
        Object obj = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                z5e E0 = of4Var.E0(0, 3);
                of4Var.F0(new if0(-9223372036854775807L));
                of4Var.S();
                cx4 cx4Var = (cx4) obj;
                bx4 a = cx4Var.a();
                a.s = vt7.n("text/x-unknown");
                a.k = cx4Var.t;
                ayb.t(a, E0);
                break;
            default:
                ((nv7) obj).f(new g9a(of4Var, b2));
                break;
        }
    }

    @Override // mf4
    public final void release() {
        byte b = this.a;
    }

    public uh3(cx4 cx4Var) {
        this.a = (byte) 0;
        this.b = cx4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
