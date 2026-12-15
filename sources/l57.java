// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l57 implements t57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t57 b;

    public /* synthetic */ l57(t57 t57Var, byte b) {
        this.a = b;
        this.b = t57Var;
    }

    @Override // t57
    public final Object k(d47 d47Var, a37 a37Var, int i) {
        byte b = this.a;
        t57 t57Var = this.b;
        switch (b) {
            case 0:
                if (d47Var != null) {
                    throw new ClassCastException();
                }
                w57.e(null, a37Var, i, t57Var, new qh((Object) a37Var, i, (byte) 13));
                throw null;
            default:
                return w57.e(d47Var, a37Var, i, t57Var, new wf(d47Var, a37Var, i, (byte) 9));
        }
    }
}
