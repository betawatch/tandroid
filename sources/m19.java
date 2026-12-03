// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class m19 implements q37 {
    public final e93 a;
    public final h48 b;
    public final n17 c;
    public final qdf d;
    public final int e;

    public m19(e93 e93Var, cd3 cd3Var) {
        h48 h48Var = new h48(cd3Var, (byte) 21);
        n17 n17Var = new n17();
        qdf qdfVar = new qdf((byte) 17);
        this.a = e93Var;
        this.b = h48Var;
        this.c = n17Var;
        this.d = qdfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // q37
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final n19 d(bx6 bx6Var) {
        bx6Var.b.getClass();
        return new n19(bx6Var, this.a, this.b, this.c.H(bx6Var), this.d, this.e, null);
    }

    @Override // q37
    public final q37 a() {
        return this;
    }

    @Override // q37
    public final q37 b() {
        return this;
    }

    @Override // q37
    public final q37 c(lpf lpfVar) {
        return this;
    }
}
