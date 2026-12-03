// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class m84 implements yb6, k37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m84(int i, hl8 hl8Var, hl8 hl8Var2) {
        this.a = i;
        this.b = hl8Var;
        this.c = hl8Var2;
    }

    @Override // k37
    public final void a(t07 t07Var, int i) {
        ((o37) this.b).S(t07Var, i, this.a, (l37) this.c);
    }

    @Override // yb6
    public final void invoke(Object obj) {
        hl8 hl8Var = (hl8) this.b;
        hl8 hl8Var2 = (hl8) this.c;
        gl8 gl8Var = (gl8) obj;
        byte b = this.a;
        gl8Var.e(b);
        gl8Var.A(b, hl8Var, hl8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ m84(o37 o37Var, int i, l37 l37Var) {
        this.b = o37Var;
        this.a = i;
        this.c = l37Var;
    }
}
