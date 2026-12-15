// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class h94 implements pe6, p57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h94(int i, to8 to8Var, to8 to8Var2) {
        this.a = i;
        this.b = to8Var;
        this.c = to8Var2;
    }

    @Override // p57
    public final void a(x27 x27Var, int i) {
        ((t57) this.b).S(x27Var, i, this.a, (q57) this.c);
    }

    @Override // pe6
    public final void invoke(Object obj) {
        to8 to8Var = (to8) this.b;
        to8 to8Var2 = (to8) this.c;
        so8 so8Var = (so8) obj;
        byte b = this.a;
        so8Var.h(b);
        so8Var.A(b, to8Var, to8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ h94(t57 t57Var, int i, q57 q57Var) {
        this.b = t57Var;
        this.a = i;
        this.c = q57Var;
    }
}
