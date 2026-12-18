// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class t07 extends i07 {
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

    @Override // i07
    public final String a() {
        if (this.L != null) {
            kj4.H(ztc.w0);
            return kj4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return py5.w(this.C).getAbsolutePath();
        }
        kj4.H(ztc.w0);
        return kj4.L(this.J, null, true, true).getAbsolutePath();
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final t07 clone() {
        t07 t07Var = new t07();
        t07Var.B = this.B;
        t07Var.C = this.C;
        t07Var.D = this.D;
        t07Var.E = this.E;
        t07Var.F = this.F;
        t07Var.G = this.G;
        t07Var.H = this.H;
        t07Var.I = this.I;
        t07Var.J = this.J;
        t07Var.K = this.K;
        t07Var.L = this.L;
        t07Var.M = this.M;
        t07Var.N = this.N;
        t07Var.O = this.O;
        return t07Var;
    }

    public final String g() {
        if (this.L != null) {
            kj4.H(ztc.w0);
            return kj4.L(this.L, null, true, true).getAbsolutePath();
        }
        if (this.J == null) {
            return this.C;
        }
        kj4.H(ztc.w0);
        return kj4.L(this.J, null, true, true).getAbsolutePath();
    }
}
