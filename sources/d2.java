// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public abstract class d2 implements iz2 {
    public final jz2 a;

    public d2(jz2 jz2Var) {
        this.a = jz2Var;
    }

    @Override // kz2
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    @Override // kz2
    public iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override // iz2
    public final jz2 getKey() {
        return this.a;
    }

    @Override // kz2
    public kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    @Override // kz2
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }
}
