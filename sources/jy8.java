// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jy8 implements y07 {
    public final o73 a;
    public final t08 b;
    public final vy6 c;
    public final w9f d;
    public final int e;

    public jy8(o73 o73Var, mb3 mb3Var) {
        t08 t08Var = new t08(mb3Var, (byte) 22);
        vy6 vy6Var = new vy6();
        w9f w9fVar = new w9f((byte) 17);
        this.a = o73Var;
        this.b = t08Var;
        this.c = vy6Var;
        this.d = w9fVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // y07
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final ky8 d(ju6 ju6Var) {
        ju6Var.b.getClass();
        return new ky8(ju6Var, this.a, this.b, this.c.G(ju6Var), this.d, this.e, null);
    }

    @Override // y07
    public final y07 a() {
        return this;
    }

    @Override // y07
    public final y07 b() {
        return this;
    }

    @Override // y07
    public final y07 c(rlf rlfVar) {
        return this;
    }
}
