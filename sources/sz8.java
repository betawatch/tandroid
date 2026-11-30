// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class sz8 implements z17 {
    public final r73 a;
    public final o28 b;
    public final wz6 c;
    public final obf d;
    public final int e;

    public sz8(r73 r73Var, pb3 pb3Var) {
        o28 o28Var = new o28(pb3Var, (byte) 21);
        wz6 wz6Var = new wz6();
        obf obfVar = new obf((byte) 17);
        this.a = r73Var;
        this.b = o28Var;
        this.c = wz6Var;
        this.d = obfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // z17
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final tz8 d(lv6 lv6Var) {
        lv6Var.b.getClass();
        return new tz8(lv6Var, this.a, this.b, this.c.F(lv6Var), this.d, this.e, null);
    }

    @Override // z17
    public final z17 a() {
        return this;
    }

    @Override // z17
    public final z17 b() {
        return this;
    }

    @Override // z17
    public final z17 c(jnf jnfVar) {
        return this;
    }
}
