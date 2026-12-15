// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class k94 implements se6, t57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k94(int i, xo8 xo8Var, xo8 xo8Var2) {
        this.a = i;
        this.b = xo8Var;
        this.c = xo8Var2;
    }

    @Override // t57
    public final void a(b37 b37Var, int i) {
        ((x57) this.b).S(b37Var, i, this.a, (u57) this.c);
    }

    @Override // se6
    public final void invoke(Object obj) {
        xo8 xo8Var = (xo8) this.b;
        xo8 xo8Var2 = (xo8) this.c;
        wo8 wo8Var = (wo8) obj;
        byte b = this.a;
        wo8Var.h(b);
        wo8Var.A(b, xo8Var, xo8Var2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k94(x57 x57Var, int i, u57 u57Var) {
        this.b = x57Var;
        this.a = i;
        this.c = u57Var;
    }
}
