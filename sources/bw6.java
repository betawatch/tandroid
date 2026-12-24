// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bw6 extends pv6 {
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

    @Override // pv6
    public final String a() {
        if (this.L != null) {
            uf4.I(znc.t0);
            return uf4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return fu5.w(this.C).getAbsolutePath();
        }
        uf4.I(znc.t0);
        return uf4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final bw6 clone() {
        bw6 bw6Var = new bw6();
        bw6Var.B = this.B;
        bw6Var.C = this.C;
        bw6Var.D = this.D;
        bw6Var.E = this.E;
        bw6Var.F = this.F;
        bw6Var.G = this.G;
        bw6Var.H = this.H;
        bw6Var.I = this.I;
        bw6Var.J = this.J;
        bw6Var.K = this.K;
        bw6Var.L = this.L;
        bw6Var.M = this.M;
        bw6Var.N = this.N;
        bw6Var.O = this.O;
        return bw6Var;
    }

    public final String g() {
        if (this.L != null) {
            uf4.I(znc.t0);
            return uf4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        uf4.I(znc.t0);
        return uf4.M(this.J, null, true, true).getAbsolutePath();
    }
}
