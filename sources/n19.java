// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class n19 implements r37 {
    public final e93 a;
    public final i48 b;
    public final o17 c;
    public final rdf d;
    public final int e;

    public n19(e93 e93Var, cd3 cd3Var) {
        i48 i48Var = new i48(cd3Var, (byte) 21);
        o17 o17Var = new o17();
        rdf rdfVar = new rdf((byte) 17);
        this.a = e93Var;
        this.b = i48Var;
        this.c = o17Var;
        this.d = rdfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // r37
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final o19 d(cx6 cx6Var) {
        cx6Var.b.getClass();
        return new o19(cx6Var, this.a, this.b, this.c.H(cx6Var), this.d, this.e, null);
    }

    @Override // r37
    public final r37 a() {
        return this;
    }

    @Override // r37
    public final r37 b() {
        return this;
    }

    @Override // r37
    public final r37 c(mpf mpfVar) {
        return this;
    }
}
