// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ef3 implements cb4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ef3() {
        this.a = (byte) 1;
        this.b = new mo7(uob.B, 16);
    }

    @Override // cb4
    public final cb4 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (mo7) this.b;
        }
    }

    @Override // cb4
    public final int b(db4 db4Var, e31 e31Var) {
        switch (this.a) {
            case 0:
                return ((yd3) db4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((mo7) this.b).b(db4Var, e31Var);
        }
    }

    @Override // cb4
    public final boolean c(db4 db4Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((mo7) this.b).c(db4Var);
        }
    }

    @Override // cb4
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((mo7) this.b).d(j, j2);
                break;
        }
    }

    @Override // cb4
    public final List e() {
        switch (this.a) {
            case 0:
                xu5 xu5Var = zu5.b;
                return ji9.e;
            default:
                return ((mo7) this.b).m;
        }
    }

    @Override // cb4
    public final void f(eb4 eb4Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fcc m0 = eb4Var.m0(0, 3);
                eb4Var.w0(new zd0(-9223372036854775807L));
                eb4Var.C();
                is4 is4Var = (is4) obj;
                hs4 a = is4Var.a();
                a.s = um7.n("text/x-unknown");
                a.k = is4Var.t;
                l4c.v(a, m0);
                break;
            default:
                ((mo7) obj).f(new lx8((Object) eb4Var, (byte) 12));
                break;
        }
    }

    @Override // cb4
    public final void release() {
        byte b = this.a;
    }

    public ef3(is4 is4Var) {
        this.a = (byte) 0;
        this.b = is4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
