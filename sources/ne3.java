// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class ne3 implements ia4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ne3() {
        this.a = (byte) 1;
        this.b = new sm7(hmb.B, 16);
    }

    @Override // ia4
    public final ia4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (sm7) this.b;
        }
    }

    @Override // ia4
    public final int b(ja4 ja4Var, z21 z21Var) {
        switch (this.a) {
            case 0:
                return ((hd3) ja4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((sm7) this.b).b(ja4Var, z21Var);
        }
    }

    @Override // ia4
    public final boolean c(ja4 ja4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((sm7) this.b).c(ja4Var);
        }
    }

    @Override // ia4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((sm7) this.b).d(j, j2);
                break;
        }
    }

    @Override // ia4
    public final List e() {
        switch (this.a) {
            case 0:
                ws5 ws5Var = ys5.b;
                return ig9.e;
            default:
                return ((sm7) this.b).m;
        }
    }

    @Override // ia4
    public final void f(ka4 ka4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p9c a0 = ka4Var.a0(0, 3);
                ka4Var.l0(new td0(-9223372036854775807L));
                ka4Var.B();
                or4 or4Var = (or4) obj;
                nr4 a = or4Var.a();
                a.s = al7.n("text/x-unknown");
                a.k = or4Var.t;
                pvb.v(a, a0);
                break;
            default:
                ((sm7) obj).f(new n59((Object) ka4Var, (byte) 9));
                break;
        }
    }

    @Override // ia4
    public final void release() {
        byte b = this.a;
    }

    public ne3(or4 or4Var) {
        this.a = (byte) 0;
        this.b = or4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
