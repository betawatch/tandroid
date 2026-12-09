// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class lu6 extends au6 {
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

    @Override // au6
    public final String a() {
        if (this.L != null) {
            hf4.H(njc.t0);
            return hf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return vs5.w(this.C).getAbsolutePath();
        }
        hf4.H(njc.t0);
        return hf4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final lu6 clone() {
        lu6 lu6Var = new lu6();
        lu6Var.B = this.B;
        lu6Var.C = this.C;
        lu6Var.D = this.D;
        lu6Var.E = this.E;
        lu6Var.F = this.F;
        lu6Var.G = this.G;
        lu6Var.H = this.H;
        lu6Var.I = this.I;
        lu6Var.J = this.J;
        lu6Var.K = this.K;
        lu6Var.L = this.L;
        lu6Var.M = this.M;
        lu6Var.N = this.N;
        lu6Var.O = this.O;
        return lu6Var;
    }

    public final String g() {
        if (this.L != null) {
            hf4.H(njc.t0);
            return hf4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        hf4.H(njc.t0);
        return hf4.L(this.J, null, true, true).getAbsolutePath();
    }
}
