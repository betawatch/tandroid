// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class os6 extends ds6 {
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

    @Override // ds6
    public final String a() {
        if (this.L != null) {
            pe4.H(xgc.t0);
            return pe4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return br5.w(this.C).getAbsolutePath();
        }
        pe4.H(xgc.t0);
        return pe4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final os6 clone() {
        os6 os6Var = new os6();
        os6Var.B = this.B;
        os6Var.C = this.C;
        os6Var.D = this.D;
        os6Var.E = this.E;
        os6Var.F = this.F;
        os6Var.G = this.G;
        os6Var.H = this.H;
        os6Var.I = this.I;
        os6Var.J = this.J;
        os6Var.K = this.K;
        os6Var.L = this.L;
        os6Var.M = this.M;
        os6Var.N = this.N;
        os6Var.O = this.O;
        return os6Var;
    }

    public final String g() {
        if (this.L != null) {
            pe4.H(xgc.t0);
            return pe4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        pe4.H(xgc.t0);
        return pe4.L(this.J, null, true, true).getAbsolutePath();
    }
}
