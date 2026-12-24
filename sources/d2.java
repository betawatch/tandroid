// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class d2 implements yz2 {
    public final zz2 a;

    public d2(zz2 zz2Var) {
        this.a = zz2Var;
    }

    @Override // a03
    public final Object fold(Object obj, ow4 ow4Var) {
        return ow4Var.invoke(obj, this);
    }

    @Override // a03
    public yz2 get(zz2 zz2Var) {
        return yre.a(this, zz2Var);
    }

    @Override // yz2
    public final zz2 getKey() {
        return this.a;
    }

    @Override // a03
    public a03 minusKey(zz2 zz2Var) {
        return yre.b(this, zz2Var);
    }

    @Override // a03
    public final a03 plus(a03 a03Var) {
        return yre.c(this, a03Var);
    }
}
