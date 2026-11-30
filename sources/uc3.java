// default package

import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class uc3 implements p84 {
    public final /* synthetic */ byte a;
    public final Object b;

    public uc3() {
        this.a = (byte) 1;
        this.b = new kk7(nib.B, 16);
    }

    @Override // p84
    public final p84 a() {
        switch (this.a) {
            case 0:
                return this;
            default:
                return (kk7) this.b;
        }
    }

    @Override // p84
    public final int b(q84 q84Var, w11 w11Var) {
        switch (this.a) {
            case 0:
                return ((ob3) q84Var).l(ConnectionsManager.DEFAULT_DATACENTER_ID) != -1 ? 0 : -1;
            default:
                return ((kk7) this.b).b(q84Var, w11Var);
        }
    }

    @Override // p84
    public final boolean c(q84 q84Var) {
        switch (this.a) {
            case 0:
                return true;
            default:
                return ((kk7) this.b).c(q84Var);
        }
    }

    @Override // p84
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                break;
            default:
                ((kk7) this.b).d(j, j2);
                break;
        }
    }

    @Override // p84
    public final List e() {
        switch (this.a) {
            case 0:
                qq5 qq5Var = sq5.b;
                return yc9.e;
            default:
                return ((kk7) this.b).m;
        }
    }

    @Override // p84
    public final void f(r84 r84Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                v5c e0 = r84Var.e0(0, 3);
                r84Var.m0(new qc0(-9223372036854775807L));
                r84Var.C();
                np4 np4Var = (np4) obj;
                mp4 a = np4Var.a();
                a.s = oi7.n("text/x-unknown");
                a.k = np4Var.t;
                irb.w(a, e0);
                break;
            default:
                ((kk7) obj).f(new eb9((Object) r84Var, (byte) 6));
                break;
        }
    }

    @Override // p84
    public final void release() {
        byte b = this.a;
    }

    public uc3(np4 np4Var) {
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
