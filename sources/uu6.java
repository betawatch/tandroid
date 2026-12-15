// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uu6 extends ju6 {
    public String B;
    public String C;
    public String D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public CharSequence I;
    public TLRPC.Document J;
    public TLRPC.Photo K;
    public TLRPC.PhotoSize L;
    public TLRPC.PhotoSize M;
    public TLRPC.BotInlineResult N;
    public HashMap O;

    @Override // ju6
    public final String a() {
        if (this.L != null) {
            uf4.H(wkc.t0);
            return uf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return pt5.w(this.C).getAbsolutePath();
        }
        uf4.H(wkc.t0);
        return uf4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final uu6 clone() {
        uu6 uu6Var = new uu6();
        uu6Var.B = this.B;
        uu6Var.C = this.C;
        uu6Var.D = this.D;
        uu6Var.E = this.E;
        uu6Var.F = this.F;
        uu6Var.G = this.G;
        uu6Var.H = this.H;
        uu6Var.I = this.I;
        uu6Var.J = this.J;
        uu6Var.K = this.K;
        uu6Var.L = this.L;
        uu6Var.M = this.M;
        uu6Var.N = this.N;
        uu6Var.O = this.O;
        return uu6Var;
    }

    public final String g() {
        if (this.L != null) {
            uf4.H(wkc.t0);
            return uf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        uf4.H(wkc.t0);
        return uf4.L(this.J, null, true, true).getAbsolutePath();
    }
}
