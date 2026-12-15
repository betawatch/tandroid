// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class l59 implements b67 {
    public final aa3 a;
    public final a88 b;
    public final y37 c;
    public final cif d;
    public final int e;

    public l59(aa3 aa3Var, zd3 zd3Var) {
        a88 a88Var = new a88(zd3Var, (byte) 21);
        y37 y37Var = new y37();
        cif cifVar = new cif((byte) 17);
        this.a = aa3Var;
        this.b = a88Var;
        this.c = y37Var;
        this.d = cifVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // b67
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final m59 d(nz6 nz6Var) {
        nz6Var.b.getClass();
        return new m59(nz6Var, this.a, this.b, this.c.G(nz6Var), this.d, this.e, null);
    }

    @Override // b67
    public final b67 a() {
        return this;
    }

    @Override // b67
    public final b67 b() {
        return this;
    }

    @Override // b67
    public final b67 c(ytf ytfVar) {
        return this;
    }
}
