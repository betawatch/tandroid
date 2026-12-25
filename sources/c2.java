// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class c2 implements g23 {
    public final h23 a;

    public c2(h23 h23Var) {
        this.a = h23Var;
    }

    @Override // i23
    public final Object fold(Object obj, o15 o15Var) {
        return o15Var.invoke(obj, this);
    }

    @Override // i23
    public g23 get(h23 h23Var) {
        return q1f.a(this, h23Var);
    }

    @Override // g23
    public final h23 getKey() {
        return this.a;
    }

    @Override // i23
    public i23 minusKey(h23 h23Var) {
        return q1f.b(this, h23Var);
    }

    @Override // i23
    public final i23 plus(i23 i23Var) {
        return q1f.c(this, i23Var);
    }
}
