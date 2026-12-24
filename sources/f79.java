// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class f79 implements e77 {
    public final v93 a;
    public final e78 b;
    public final b57 c;
    public final llf d;
    public final int e;

    public f79(v93 v93Var, td3 td3Var) {
        e78 e78Var = new e78(td3Var, (byte) 24);
        b57 b57Var = new b57();
        llf llfVar = new llf((byte) 17);
        this.a = v93Var;
        this.b = e78Var;
        this.c = b57Var;
        this.d = llfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // e77
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final g79 d(p07 p07Var) {
        p07Var.b.getClass();
        return new g79(p07Var, this.a, this.b, this.c.G(p07Var), this.d, this.e, null);
    }

    @Override // e77
    public final e77 a() {
        return this;
    }

    @Override // e77
    public final e77 b() {
        return this;
    }

    @Override // e77
    public final e77 c(gxf gxfVar) {
        return this;
    }
}
