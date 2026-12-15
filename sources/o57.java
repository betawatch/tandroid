// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class o57 implements w57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w57 b;

    public /* synthetic */ o57(w57 w57Var, byte b) {
        this.a = b;
        this.b = w57Var;
    }

    @Override // w57
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        byte b = this.a;
        w57 w57Var = this.b;
        switch (b) {
            case 0:
                if (g47Var != null) {
                    throw new ClassCastException();
                }
                z57.e(null, d37Var, i, w57Var, new qh((Object) d37Var, i, (byte) 13));
                throw null;
            default:
                return z57.e(g47Var, d37Var, i, w57Var, new wf(g47Var, d37Var, i, (byte) 9));
        }
    }
}
