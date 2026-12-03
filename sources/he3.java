// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class he3 implements fa4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public he3() {
        this.a = (byte) 1;
        this.b = new bm7(mkb.B, 16);
    }

    @Override // fa4
    public final fa4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (bm7) this.b;
        }
    }

    @Override // fa4
    public final int b(ga4 ga4Var, t21 t21Var) {
        switch (this.a) {
            case 0:
                return ((bd3) ga4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((bm7) this.b).b(ga4Var, t21Var);
        }
    }

    @Override // fa4
    public final boolean c(ga4 ga4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((bm7) this.b).c(ga4Var);
        }
    }

    @Override // fa4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((bm7) this.b).d(j, j2);
                break;
        }
    }

    @Override // fa4
    public final List e() {
        switch (this.a) {
            case 0:
                hs5 hs5Var = js5.b;
                return te9.e;
            default:
                return ((bm7) this.b).m;
        }
    }

    @Override // fa4
    public final void f(ha4 ha4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v7c e0 = ha4Var.e0(0, 3);
                ha4Var.m0(new nd0(-9223372036854775807L));
                ha4Var.B();
                dr4 dr4Var = (dr4) obj;
                cr4 a = dr4Var.a();
                a.s = jk7.n("text/x-unknown");
                a.k = dr4Var.t;
                utb.v(a, e0);
                break;
            default:
                ((bm7) obj).f(new gw8((Object) ha4Var, (byte) 10));
                break;
        }
    }

    @Override // fa4
    public final void release() {
        byte b = this.a;
    }

    public he3(dr4 dr4Var) {
        this.a = (byte) 0;
        this.b = dr4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
