// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j17 extends y07 {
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

    @Override // y07
    public final String a() {
        if (this.L != null) {
            gk4.I(aee.w0);
            return gk4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return lz5.w(this.C).getAbsolutePath();
        }
        gk4.I(aee.w0);
        return gk4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final j17 clone() {
        j17 j17Var = new j17();
        j17Var.B = this.B;
        j17Var.C = this.C;
        j17Var.D = this.D;
        j17Var.E = this.E;
        j17Var.F = this.F;
        j17Var.G = this.G;
        j17Var.H = this.H;
        j17Var.I = this.I;
        j17Var.J = this.J;
        j17Var.K = this.K;
        j17Var.L = this.L;
        j17Var.M = this.M;
        j17Var.N = this.N;
        j17Var.O = this.O;
        return j17Var;
    }

    public final String g() {
        if (this.L != null) {
            gk4.I(aee.w0);
            return gk4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        gk4.I(aee.w0);
        return gk4.M(this.J, null, true, true).getAbsolutePath();
    }
}
