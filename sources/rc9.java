// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class rc9 implements ic7 {
    public final bc3 a;
    public final yb8 b;
    public final s63 c;
    public final jgg d;
    public final int e;

    public rc9(bc3 bc3Var, pg3 pg3Var) {
        yb8 yb8Var = new yb8(pg3Var, (byte) 25);
        s63 s63Var = new s63((byte) 3);
        jgg jggVar = new jgg();
        this.a = bc3Var;
        this.b = yb8Var;
        this.c = s63Var;
        this.d = jggVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // ic7
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final sc9 d(x57 x57Var) {
        x57Var.b.getClass();
        return new sc9(x57Var, this.a, this.b, this.c.q(x57Var), this.d, this.e, null);
    }

    @Override // ic7
    public final ic7 a() {
        return this;
    }

    @Override // ic7
    public final ic7 c() {
        return this;
    }

    @Override // ic7
    public final ic7 b(nch nchVar) {
        return this;
    }
}
