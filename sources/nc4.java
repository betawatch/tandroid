// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nc4 implements yj6, lb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nc4(int i, qv8 qv8Var, qv8 qv8Var2) {
        this.a = i;
        this.b = qv8Var;
        this.c = qv8Var2;
    }

    @Override // lb7
    public final void a(v87 v87Var, int i) {
        ((pb7) this.b).S(v87Var, i, this.a, (mb7) this.c);
    }

    @Override // yj6
    public final void invoke(Object obj) {
        qv8 qv8Var = (qv8) this.b;
        qv8 qv8Var2 = (qv8) this.c;
        pv8 pv8Var = (pv8) obj;
        byte b = this.a;
        pv8Var.f(b);
        pv8Var.B(b, qv8Var, qv8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nc4(pb7 pb7Var, int i, mb7 mb7Var) {
        this.b = pb7Var;
        this.a = i;
        this.c = mb7Var;
    }
}
