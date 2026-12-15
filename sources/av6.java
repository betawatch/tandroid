// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class av6 extends ou6 {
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

    @Override // ou6
    public final String a() {
        if (this.L != null) {
            xf4.H(ilc.t0);
            return xf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return ut5.w(this.C).getAbsolutePath();
        }
        xf4.H(ilc.t0);
        return xf4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final av6 clone() {
        av6 av6Var = new av6();
        av6Var.B = this.B;
        av6Var.C = this.C;
        av6Var.D = this.D;
        av6Var.E = this.E;
        av6Var.F = this.F;
        av6Var.G = this.G;
        av6Var.H = this.H;
        av6Var.I = this.I;
        av6Var.J = this.J;
        av6Var.K = this.K;
        av6Var.L = this.L;
        av6Var.M = this.M;
        av6Var.N = this.N;
        av6Var.O = this.O;
        return av6Var;
    }

    public final String g() {
        if (this.L != null) {
            xf4.H(ilc.t0);
            return xf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        xf4.H(ilc.t0);
        return xf4.L(this.J, null, true, true).getAbsolutePath();
    }
}
