// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class at6 extends ps6 {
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

    @Override // ps6
    public final String a() {
        if (this.L != null) {
            ze4.H(nic.t0);
            return ze4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return kr5.w(this.C).getAbsolutePath();
        }
        ze4.H(nic.t0);
        return ze4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final at6 clone() {
        at6 at6Var = new at6();
        at6Var.B = this.B;
        at6Var.C = this.C;
        at6Var.D = this.D;
        at6Var.E = this.E;
        at6Var.F = this.F;
        at6Var.G = this.G;
        at6Var.H = this.H;
        at6Var.I = this.I;
        at6Var.J = this.J;
        at6Var.K = this.K;
        at6Var.L = this.L;
        at6Var.M = this.M;
        at6Var.N = this.N;
        at6Var.O = this.O;
        return at6Var;
    }

    public final String g() {
        if (this.L != null) {
            ze4.H(nic.t0);
            return ze4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        ze4.H(nic.t0);
        return ze4.L(this.J, null, true, true).getAbsolutePath();
    }
}
