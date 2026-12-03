// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class n19 implements s37 {
    public final f93 a;
    public final i48 b;
    public final p17 c;
    public final qdf d;
    public final int e;

    public n19(f93 f93Var, dd3 dd3Var) {
        i48 i48Var = new i48(dd3Var, (byte) 21);
        p17 p17Var = new p17();
        qdf qdfVar = new qdf((byte) 17);
        this.a = f93Var;
        this.b = i48Var;
        this.c = p17Var;
        this.d = qdfVar;
        this.e = TLObject.FLAG_20;
    }

    @Override // s37
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final o19 d(dx6 dx6Var) {
        dx6Var.b.getClass();
        return new o19(dx6Var, this.a, this.b, this.c.H(dx6Var), this.d, this.e, null);
    }

    @Override // s37
    public final s37 a() {
        return this;
    }

    @Override // s37
    public final s37 b() {
        return this;
    }

    @Override // s37
    public final s37 c(lpf lpfVar) {
        return this;
    }
}
