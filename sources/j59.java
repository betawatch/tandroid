// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class j59 implements z57 {
    public final aa3 a;
    public final y78 b;
    public final w37 c;
    public final aif d;
    public final int e;

    public j59(aa3 aa3Var, zd3 zd3Var) {
        y78 y78Var = new y78(zd3Var, (byte) 21);
        w37 w37Var = new w37();
        aif aifVar = new aif((byte) 17);
        this.a = aa3Var;
        this.b = y78Var;
        this.c = w37Var;
        this.d = aifVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // z57
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final k59 d(lz6 lz6Var) {
        lz6Var.b.getClass();
        return new k59(lz6Var, this.a, this.b, this.c.G(lz6Var), this.d, this.e, null);
    }

    @Override // z57
    public final z57 a() {
        return this;
    }

    @Override // z57
    public final z57 b() {
        return this;
    }

    @Override // z57
    public final z57 c(wtf wtfVar) {
        return this;
    }
}
