// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class d2 implements rz2 {
    public final sz2 a;

    public d2(sz2 sz2Var) {
        this.a = sz2Var;
    }

    @Override // tz2
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(obj, this);
    }

    @Override // tz2
    public rz2 get(sz2 sz2Var) {
        return xme.a(this, sz2Var);
    }

    @Override // rz2
    public final sz2 getKey() {
        return this.a;
    }

    @Override // tz2
    public tz2 minusKey(sz2 sz2Var) {
        return xme.b(this, sz2Var);
    }

    @Override // tz2
    public final tz2 plus(tz2 tz2Var) {
        return xme.c(this, tz2Var);
    }
}
