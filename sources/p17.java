// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p17 extends e17 {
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

    @Override // e17
    public final String a() {
        if (this.L != null) {
            mk4.I(yuc.w0);
            return mk4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return sz5.w(this.C).getAbsolutePath();
        }
        mk4.I(yuc.w0);
        return mk4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final p17 clone() {
        p17 p17Var = new p17();
        p17Var.B = this.B;
        p17Var.C = this.C;
        p17Var.D = this.D;
        p17Var.E = this.E;
        p17Var.F = this.F;
        p17Var.G = this.G;
        p17Var.H = this.H;
        p17Var.I = this.I;
        p17Var.J = this.J;
        p17Var.K = this.K;
        p17Var.L = this.L;
        p17Var.M = this.M;
        p17Var.N = this.N;
        p17Var.O = this.O;
        return p17Var;
    }

    public final String g() {
        if (this.L != null) {
            mk4.I(yuc.w0);
            return mk4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        mk4.I(yuc.w0);
        return mk4.M(this.J, null, true, true).getAbsolutePath();
    }
}
