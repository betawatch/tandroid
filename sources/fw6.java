// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fw6 extends uv6 {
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
    public ntb N;
    public HashMap O;

    @Override // uv6
    public final String a() {
        if (this.L != null) {
            pg4.I(t9f.w0);
            return pg4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return zt5.w(this.C).getAbsolutePath();
        }
        pg4.I(t9f.w0);
        return pg4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final fw6 clone() {
        fw6 fw6Var = new fw6();
        fw6Var.B = this.B;
        fw6Var.C = this.C;
        fw6Var.D = this.D;
        fw6Var.E = this.E;
        fw6Var.F = this.F;
        fw6Var.G = this.G;
        fw6Var.H = this.H;
        fw6Var.I = this.I;
        fw6Var.J = this.J;
        fw6Var.K = this.K;
        fw6Var.L = this.L;
        fw6Var.M = this.M;
        fw6Var.N = this.N;
        fw6Var.O = this.O;
        return fw6Var;
    }

    public final String g() {
        if (this.L != null) {
            pg4.I(t9f.w0);
            return pg4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        pg4.I(t9f.w0);
        return pg4.M(this.J, null, true, true).getAbsolutePath();
    }
}
