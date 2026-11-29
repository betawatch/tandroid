// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class sy8 implements r17 {
    public final n83 a;
    public final ez7 b;
    public final oz6 c;
    public final iaf d;
    public final int e;

    public sy8(n83 n83Var, lc3 lc3Var) {
        ez7 ez7Var = new ez7(lc3Var, (byte) 24);
        oz6 oz6Var = new oz6();
        iaf iafVar = new iaf((byte) 17);
        this.a = n83Var;
        this.b = ez7Var;
        this.c = oz6Var;
        this.d = iafVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // r17
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ty8 d(dv6 dv6Var) {
        dv6Var.b.getClass();
        return new ty8(dv6Var, this.a, this.b, this.c.F(dv6Var), this.d, this.e, null);
    }

    @Override // r17
    public final r17 a() {
        return this;
    }

    @Override // r17
    public final r17 b() {
        return this;
    }

    @Override // r17
    public final r17 c(dmf dmfVar) {
        return this;
    }
}
