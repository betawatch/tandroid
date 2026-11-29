// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class qd3 implements h94 {
    public final /* synthetic */ byte a;
    public final Object b;

    public qd3() {
        this.a = (byte) 1;
        this.b = new dk7(qhb.B, 16);
    }

    @Override // h94
    public final h94 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (dk7) this.b;
        }
    }

    @Override // h94
    public final int b(i94 i94Var, v21 v21Var) {
        switch (this.a) {
            case 0:
                return ((kc3) i94Var).l(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((dk7) this.b).b(i94Var, v21Var);
        }
    }

    @Override // h94
    public final boolean c(i94 i94Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((dk7) this.b).c(i94Var);
        }
    }

    @Override // h94
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((dk7) this.b).d(j, j2);
                break;
        }
    }

    @Override // h94
    public final List e() {
        switch (this.a) {
            case 0:
                iq5 iq5Var = kq5.b;
                return bc9.e;
            default:
                return ((dk7) this.b).m;
        }
    }

    @Override // h94
    public final void f(j94 j94Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                y4c e0 = j94Var.e0(0, 3);
                j94Var.m0(new qd0(-9223372036854775807L));
                j94Var.B();
                np4 np4Var = (np4) obj;
                mp4 a = np4Var.a();
                a.s = hi7.n("text/x-unknown");
                a.k = np4Var.t;
                yqb.v(a, e0);
                break;
            default:
                ((dk7) obj).f(new ha9((Object) j94Var, (byte) 6));
                break;
        }
    }

    @Override // h94
    public final void release() {
        byte b = this.a;
    }

    public qd3(np4 np4Var) {
        this.a = (byte) 0;
        this.b = np4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
