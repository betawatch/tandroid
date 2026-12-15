// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class j94 implements re6, s57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j94(int i, wo8 wo8Var, wo8 wo8Var2) {
        this.a = i;
        this.b = wo8Var;
        this.c = wo8Var2;
    }

    @Override // s57
    public final void a(a37 a37Var, int i) {
        ((w57) this.b).S(a37Var, i, this.a, (t57) this.c);
    }

    @Override // re6
    public final void invoke(Object obj) {
        wo8 wo8Var = (wo8) this.b;
        wo8 wo8Var2 = (wo8) this.c;
        vo8 vo8Var = (vo8) obj;
        byte b = this.a;
        vo8Var.h(b);
        vo8Var.A(b, wo8Var, wo8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ j94(w57 w57Var, int i, t57 t57Var) {
        this.b = w57Var;
        this.a = i;
        this.c = t57Var;
    }
}
