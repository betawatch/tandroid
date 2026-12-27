// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class rd9 implements wc7 {
    public final cc3 a;
    public final ha8 b;
    public final t63 c;
    public final yhg d;
    public final int e;

    public rd9(cc3 cc3Var, qg3 qg3Var) {
        ha8 ha8Var = new ha8(qg3Var, (byte) 27);
        t63 t63Var = new t63((byte) 3);
        yhg yhgVar = new yhg();
        this.a = cc3Var;
        this.b = ha8Var;
        this.c = t63Var;
        this.d = yhgVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // wc7
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final sd9 d(l67 l67Var) {
        l67Var.b.getClass();
        return new sd9(l67Var, this.a, this.b, this.c.q(l67Var), this.d, this.e, null);
    }

    @Override // wc7
    public final wc7 a() {
        return this;
    }

    @Override // wc7
    public final wc7 c() {
        return this;
    }

    @Override // wc7
    public final wc7 b(ceh cehVar) {
        return this;
    }
}
