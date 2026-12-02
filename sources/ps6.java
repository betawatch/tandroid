// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ps6 extends es6 {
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

    @Override // es6
    public final String a() {
        if (this.L != null) {
            qe4.H(ygc.t0);
            return qe4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return cr5.w(this.C).getAbsolutePath();
        }
        qe4.H(ygc.t0);
        return qe4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final ps6 clone() {
        ps6 ps6Var = new ps6();
        ps6Var.B = this.B;
        ps6Var.C = this.C;
        ps6Var.D = this.D;
        ps6Var.E = this.E;
        ps6Var.F = this.F;
        ps6Var.G = this.G;
        ps6Var.H = this.H;
        ps6Var.I = this.I;
        ps6Var.J = this.J;
        ps6Var.K = this.K;
        ps6Var.L = this.L;
        ps6Var.M = this.M;
        ps6Var.N = this.N;
        ps6Var.O = this.O;
        return ps6Var;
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
