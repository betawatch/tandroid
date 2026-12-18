// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class c2 implements g13 {
    public final h13 a;

    public c2(h13 h13Var) {
        this.a = h13Var;
    }

    @Override // i13
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(obj, this);
    }

    @Override // i13
    public g13 get(h13 h13Var) {
        return f0f.a(this, h13Var);
    }

    @Override // g13
    public final h13 getKey() {
        return this.a;
    }

    @Override // i13
    public i13 minusKey(h13 h13Var) {
        return f0f.b(this, h13Var);
    }

    @Override // i13
    public final i13 plus(i13 i13Var) {
        return f0f.c(this, i13Var);
    }
}
