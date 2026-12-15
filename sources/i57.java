// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class i57 implements q57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q57 b;

    public /* synthetic */ i57(q57 q57Var, byte b) {
        this.a = b;
        this.b = q57Var;
    }

    @Override // q57
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        byte b = this.a;
        q57 q57Var = this.b;
        switch (b) {
            case 0:
                if (a47Var != null) {
                    throw new ClassCastException();
                }
                t57.e(null, x27Var, i, q57Var, new qh((Object) x27Var, i, (byte) 13));
                throw null;
            default:
                return t57.e(a47Var, x27Var, i, q57Var, new wf(a47Var, x27Var, i, (byte) 9));
        }
    }
}
