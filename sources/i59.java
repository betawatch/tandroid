// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class i59 implements y57 {
    public final aa3 a;
    public final x78 b;
    public final v37 c;
    public final yhf d;
    public final int e;

    public i59(aa3 aa3Var, zd3 zd3Var) {
        x78 x78Var = new x78(zd3Var, (byte) 21);
        v37 v37Var = new v37();
        yhf yhfVar = new yhf((byte) 17);
        this.a = aa3Var;
        this.b = x78Var;
        this.c = v37Var;
        this.d = yhfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // y57
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final j59 d(kz6 kz6Var) {
        kz6Var.b.getClass();
        return new j59(kz6Var, this.a, this.b, this.c.G(kz6Var), this.d, this.e, null);
    }

    @Override // y57
    public final y57 a() {
        return this;
    }

    @Override // y57
    public final y57 b() {
        return this;
    }

    @Override // y57
    public final y57 c(utf utfVar) {
        return this;
    }
}
