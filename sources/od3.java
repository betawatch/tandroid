// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class od3 implements k94 {
    public final /* synthetic */ byte a;
    public final Object b;

    public od3() {
        this.a = (byte) 1;
        this.b = new ll7(tjb.B, 16);
    }

    @Override // k94
    public final k94 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (ll7) this.b;
        }
    }

    @Override // k94
    public final int b(l94 l94Var, h21 h21Var) {
        switch (this.a) {
            case 0:
                return ((ic3) l94Var).j(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((ll7) this.b).b(l94Var, h21Var);
        }
    }

    @Override // k94
    public final boolean c(l94 l94Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((ll7) this.b).c(l94Var);
        }
    }

    @Override // k94
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((ll7) this.b).d(j, j2);
                break;
        }
    }

    @Override // k94
    public final List e() {
        switch (this.a) {
            case 0:
                mr5 mr5Var = or5.b;
                return de9.e;
            default:
                return ((ll7) this.b).m;
        }
    }

    @Override // k94
    public final void f(m94 m94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c7c c0 = m94Var.c0(0, 3);
                m94Var.f0(new ad0(-9223372036854775807L));
                m94Var.B();
                jq4 jq4Var = (jq4) obj;
                iq4 a = jq4Var.a();
                a.s = pj7.n("text/x-unknown");
                a.k = jq4Var.t;
                psb.w(a, c0);
                break;
            default:
                ((ll7) obj).f(new bc9((Object) m94Var, (byte) 7));
                break;
        }
    }

    @Override // k94
    public final void release() {
        byte b = this.a;
    }

    public od3(jq4 jq4Var) {
        this.a = (byte) 0;
        this.b = jq4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
