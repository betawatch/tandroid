// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pq6 extends eq6 {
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

    @Override // eq6
    public final String a() {
        if (this.L != null) {
            ad4.G(aec.t0);
            return ad4.J(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return dp5.w(this.C).getAbsolutePath();
        }
        ad4.G(aec.t0);
        return ad4.J(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final pq6 clone() {
        pq6 pq6Var = new pq6();
        pq6Var.B = this.B;
        pq6Var.C = this.C;
        pq6Var.D = this.D;
        pq6Var.E = this.E;
        pq6Var.F = this.F;
        pq6Var.G = this.G;
        pq6Var.H = this.H;
        pq6Var.I = this.I;
        pq6Var.J = this.J;
        pq6Var.K = this.K;
        pq6Var.L = this.L;
        pq6Var.M = this.M;
        pq6Var.N = this.N;
        pq6Var.O = this.O;
        return pq6Var;
    }

    public final String g() {
        if (this.L != null) {
            ad4.G(aec.t0);
            return ad4.J(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        ad4.G(aec.t0);
        return ad4.J(this.J, null, true, true).getAbsolutePath();
    }
}
