// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qs6 extends fs6 {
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

    @Override // fs6
    public final String a() {
        if (this.L != null) {
            qe4.H(ygc.t0);
            return qe4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return dr5.w(this.C).getAbsolutePath();
        }
        qe4.H(ygc.t0);
        return qe4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final qs6 clone() {
        qs6 qs6Var = new qs6();
        qs6Var.B = this.B;
        qs6Var.C = this.C;
        qs6Var.D = this.D;
        qs6Var.E = this.E;
        qs6Var.F = this.F;
        qs6Var.G = this.G;
        qs6Var.H = this.H;
        qs6Var.I = this.I;
        qs6Var.J = this.J;
        qs6Var.K = this.K;
        qs6Var.L = this.L;
        qs6Var.M = this.M;
        qs6Var.N = this.N;
        qs6Var.O = this.O;
        return qs6Var;
    }

    public final String g() {
        if (this.L != null) {
            qe4.H(ygc.t0);
            return qe4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        qe4.H(ygc.t0);
        return qe4.L(this.J, null, true, true).getAbsolutePath();
    }
}
