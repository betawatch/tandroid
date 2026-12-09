// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class se3 implements ma4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public se3() {
        this.a = (byte) 1;
        this.b = new yn7(dnb.B, 16);
    }

    @Override // ma4
    public final ma4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (yn7) this.b;
        }
    }

    @Override // ma4
    public final int b(na4 na4Var, e31 e31Var) {
        switch (this.a) {
            case 0:
                return ((md3) na4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((yn7) this.b).b(na4Var, e31Var);
        }
    }

    @Override // ma4
    public final boolean c(na4 na4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((yn7) this.b).c(na4Var);
        }
    }

    @Override // ma4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((yn7) this.b).d(j, j2);
                break;
        }
    }

    @Override // ma4
    public final List e() {
        switch (this.a) {
            case 0:
                au5 au5Var = cu5.b;
                return mh9.e;
            default:
                return ((yn7) this.b).m;
        }
    }

    @Override // ma4
    public final void f(oa4 oa4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jac m0 = oa4Var.m0(0, 3);
                oa4Var.x0(new yd0(-9223372036854775807L));
                oa4Var.A();
                ur4 ur4Var = (ur4) obj;
                tr4 a = ur4Var.a();
                a.s = gm7.n("text/x-unknown");
                a.k = ur4Var.t;
                kwb.v(a, m0);
                break;
            default:
                ((yn7) obj).f(new wl8((Object) oa4Var, (byte) 13));
                break;
        }
    }

    @Override // ma4
    public final void release() {
        byte b = this.a;
    }

    public se3(ur4 ur4Var) {
        this.a = (byte) 0;
        this.b = ur4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
