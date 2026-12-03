// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ie3 implements fa4 {
    public final /* synthetic */ byte a;
    public final Object b;

    public ie3() {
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
    public final int b(ga4 ga4Var, u21 u21Var) {
        switch (this.a) {
            case 0:
                return ((cd3) ga4Var).k(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((bm7) this.b).b(ga4Var, u21Var);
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
                is5 is5Var = ks5.b;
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
                ha4Var.m0(new od0(-9223372036854775807L));
                ha4Var.B();
                er4 er4Var = (er4) obj;
                dr4 a = er4Var.a();
                a.s = jk7.n("text/x-unknown");
                a.k = er4Var.t;
                zzb.v(a, e0);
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

    public ie3(er4 er4Var) {
        this.a = (byte) 0;
        this.b = er4Var;
    }

    private final void g() {
    }

    private final void h() {
    }

    private final void i(long j, long j2) {
    }
}
