// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
