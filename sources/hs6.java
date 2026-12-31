// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hs6 extends xr6 {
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
    public pmb N;
    public HashMap O;

    @Override // xr6
    public final String a() {
        if (this.L != null) {
            le4.I(zhf.w0);
            return le4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return sq5.w(this.C).getAbsolutePath();
        }
        le4.I(zhf.w0);
        return le4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final hs6 clone() {
        hs6 hs6Var = new hs6();
        hs6Var.B = this.B;
        hs6Var.C = this.C;
        hs6Var.D = this.D;
        hs6Var.E = this.E;
        hs6Var.F = this.F;
        hs6Var.G = this.G;
        hs6Var.H = this.H;
        hs6Var.I = this.I;
        hs6Var.J = this.J;
        hs6Var.K = this.K;
        hs6Var.L = this.L;
        hs6Var.M = this.M;
        hs6Var.N = this.N;
        hs6Var.O = this.O;
        return hs6Var;
    }

    public final String g() {
        if (this.L != null) {
            le4.I(zhf.w0);
            return le4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        le4.I(zhf.w0);
        return le4.M(this.J, null, true, true).getAbsolutePath();
    }
}
