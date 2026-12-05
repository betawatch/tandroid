// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class he3 implements ea4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public he3() {
        this.a = (byte) 1;
        this.b = new mm7(zlb.B, 16);
    }

    @Override // ea4
    public final ea4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (mm7) this.b;
        }
    }

    @Override // ea4
    public final int b(fa4 fa4Var, u21 u21Var) {
        switch (this.a) {
            case 0:
                return ((bd3) fa4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((mm7) this.b).b(fa4Var, u21Var);
        }
    }

    @Override // ea4
    public final boolean c(fa4 fa4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((mm7) this.b).c(fa4Var);
        }
    }

    @Override // ea4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((mm7) this.b).d(j, j2);
                break;
        }
    }

    @Override // ea4
    public final List e() {
        switch (this.a) {
            case 0:
                ps5 ps5Var = rs5.b;
                return yf9.e;
            default:
                return ((mm7) this.b).m;
        }
    }

    @Override // ea4
    public final void f(ga4 ga4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                j9c e0 = ga4Var.e0(0, 3);
                ga4Var.m0(new od0(-9223372036854775807L));
                ga4Var.B();
                mr4 mr4Var = (mr4) obj;
                lr4 a = mr4Var.a();
                a.s = uk7.n("text/x-unknown");
                a.k = mr4Var.t;
                wub.w(a, e0);
                break;
            default:
                ((mm7) obj).f(new e59((Object) ga4Var, (byte) 9));
                break;
        }
    }

    @Override // ea4
    public final void release() {
        byte b = this.a;
    }

    public he3(mr4 mr4Var) {
        this.a = (byte) 0;
        this.b = mr4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
