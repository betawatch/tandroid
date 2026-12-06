// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gt6 extends vs6 {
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

    @Override // vs6
    public final String a() {
        if (this.L != null) {
            df4.H(uic.t0);
            return df4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return rr5.w(this.C).getAbsolutePath();
        }
        df4.H(uic.t0);
        return df4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final gt6 clone() {
        gt6 gt6Var = new gt6();
        gt6Var.B = this.B;
        gt6Var.C = this.C;
        gt6Var.D = this.D;
        gt6Var.E = this.E;
        gt6Var.F = this.F;
        gt6Var.G = this.G;
        gt6Var.H = this.H;
        gt6Var.I = this.I;
        gt6Var.J = this.J;
        gt6Var.K = this.K;
        gt6Var.L = this.L;
        gt6Var.M = this.M;
        gt6Var.N = this.N;
        gt6Var.O = this.O;
        return gt6Var;
    }

    public final String g() {
        if (this.L != null) {
            df4.H(uic.t0);
            return df4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        df4.H(uic.t0);
        return df4.L(this.J, null, true, true).getAbsolutePath();
    }
}
