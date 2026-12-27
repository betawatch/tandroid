// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class th3 implements lf4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public th3() {
        this.a = (byte) 1;
        this.b = new zu7(lxb.E, 16);
    }

    @Override // lf4
    public final lf4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (zu7) this.b;
        }
    }

    @Override // lf4
    public final int b(mf4 mf4Var, p41 p41Var) {
        switch (this.a) {
            case 0:
                return ((og3) mf4Var).i(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((zu7) this.b).b(mf4Var, p41Var);
        }
    }

    @Override // lf4
    public final boolean c(mf4 mf4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((zu7) this.b).c(mf4Var);
        }
    }

    @Override // lf4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((zu7) this.b).d(j, j2);
                break;
        }
    }

    @Override // lf4
    public final List e() {
        switch (this.a) {
            case 0:
                uv4 uv4Var = r06.b;
                return up9.e;
            default:
                return ((zu7) this.b).m;
        }
    }

    @Override // lf4
    public final void f(nf4 nf4Var) {
        byte b = this.a;
        Object obj = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                m4e D0 = nf4Var.D0(0, 3);
                nf4Var.E0(new if0(-9223372036854775807L));
                nf4Var.S();
                bx4 bx4Var = (bx4) obj;
                ax4 a = bx4Var.a();
                a.s = ht7.n("text/x-unknown");
                a.k = bx4Var.t;
                uwb.t(a, D0);
                break;
            default:
                ((zu7) obj).f(new h8a(nf4Var, b2));
                break;
        }
    }

    @Override // lf4
    public final void release() {
        byte b = this.a;
    }

    public th3(bx4 bx4Var) {
        this.a = (byte) 0;
        this.b = bx4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
