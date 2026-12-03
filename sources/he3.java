// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class he3 implements ea4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public he3() {
        this.a = (byte) 1;
        this.b = new am7(lkb.B, 16);
    }

    @Override // ea4
    public final ea4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (am7) this.b;
        }
    }

    @Override // ea4
    public final int b(fa4 fa4Var, t21 t21Var) {
        switch (this.a) {
            case 0:
                return ((bd3) fa4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((am7) this.b).b(fa4Var, t21Var);
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((am7) this.b).c(fa4Var);
        }
    }

    @Override // ea4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((am7) this.b).d(j, j2);
                break;
        }
    }

    @Override // ea4
    public final List e() {
        switch (this.a) {
            case 0:
                gs5 gs5Var = is5.b;
                return se9.e;
            default:
                return ((am7) this.b).m;
        }
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u7c e0 = ga4Var.e0(0, 3);
                ga4Var.m0(new nd0(-9223372036854775807L));
                ga4Var.B();
                cr4 cr4Var = (cr4) obj;
                br4 a = cr4Var.a();
                a.s = ik7.n("text/x-unknown");
                a.k = cr4Var.t;
                ttb.v(a, e0);
                break;
            default:
                ((am7) obj).f(new fw8((Object) ga4Var, (byte) 10));
                break;
        }
    }

    @Override // ea4
    public final void release() {
        byte b = this.a;
    }

    public he3(cr4 cr4Var) {
        this.a = (byte) 0;
        this.b = cr4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
