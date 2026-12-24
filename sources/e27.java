// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e27 extends t17 {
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

    @Override // t17
    public final String a() {
        if (this.L != null) {
            ok4.I(hwc.w0);
            return ok4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return wz5.w(this.C).getAbsolutePath();
        }
        ok4.I(hwc.w0);
        return ok4.M(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final e27 clone() {
        e27 e27Var = new e27();
        e27Var.B = this.B;
        e27Var.C = this.C;
        e27Var.D = this.D;
        e27Var.E = this.E;
        e27Var.F = this.F;
        e27Var.G = this.G;
        e27Var.H = this.H;
        e27Var.I = this.I;
        e27Var.J = this.J;
        e27Var.K = this.K;
        e27Var.L = this.L;
        e27Var.M = this.M;
        e27Var.N = this.N;
        e27Var.O = this.O;
        return e27Var;
    }

    public final String g() {
        if (this.L != null) {
            ok4.I(hwc.w0);
            return ok4.M(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        ok4.I(hwc.w0);
        return ok4.M(this.J, null, true, true).getAbsolutePath();
    }
}
