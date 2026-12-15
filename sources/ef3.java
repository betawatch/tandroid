// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ef3 implements bb4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ef3() {
        this.a = (byte) 1;
        this.b = new lo7(rob.B, 16);
    }

    @Override // bb4
    public final bb4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (lo7) this.b;
        }
    }

    @Override // bb4
    public final int b(cb4 cb4Var, e31 e31Var) {
        switch (this.a) {
            case 0:
                return ((yd3) cb4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((lo7) this.b).b(cb4Var, e31Var);
        }
    }

    @Override // bb4
    public final boolean c(cb4 cb4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((lo7) this.b).c(cb4Var);
        }
    }

    @Override // bb4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((lo7) this.b).d(j, j2);
                break;
        }
    }

    @Override // bb4
    public final List e() {
        switch (this.a) {
            case 0:
                wu5 wu5Var = yu5.b;
                return ii9.e;
            default:
                return ((lo7) this.b).m;
        }
    }

    @Override // bb4
    public final void f(db4 db4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                dcc m0 = db4Var.m0(0, 3);
                db4Var.w0(new zd0(-9223372036854775807L));
                db4Var.C();
                hs4 hs4Var = (hs4) obj;
                gs4 a = hs4Var.a();
                a.s = tm7.n("text/x-unknown");
                a.k = hs4Var.t;
                j4c.v(a, m0);
                break;
            default:
                ((lo7) obj).f(new kx8((Object) db4Var, (byte) 12));
                break;
        }
    }

    @Override // bb4
    public final void release() {
        byte b = this.a;
    }

    public ef3(hs4 hs4Var) {
        this.a = (byte) 0;
        this.b = hs4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
