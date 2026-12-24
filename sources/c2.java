// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class c2 implements i23 {
    public final j23 a;

    public c2(j23 j23Var) {
        this.a = j23Var;
    }

    @Override // k23
    public final Object fold(Object obj, q15 q15Var) {
        return q15Var.invoke(obj, this);
    }

    @Override // k23
    public i23 get(j23 j23Var) {
        return t2f.a(this, j23Var);
    }

    @Override // i23
    public final j23 getKey() {
        return this.a;
    }

    @Override // k23
    public k23 minusKey(j23 j23Var) {
        return t2f.b(this, j23Var);
    }

    @Override // k23
    public final k23 plus(k23 k23Var) {
        return t2f.c(this, k23Var);
    }
}
