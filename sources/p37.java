// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class p37 implements x37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x37 b;

    public /* synthetic */ p37(x37 x37Var, byte b) {
        this.a = b;
        this.b = x37Var;
    }

    @Override // x37
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        byte b = this.a;
        x37 x37Var = this.b;
        switch (b) {
            case 0:
                if (g27Var != null) {
                    throw new ClassCastException();
                }
                a47.e(null, f17Var, i, x37Var, new eh((Object) f17Var, i, (byte) 14));
                throw null;
            default:
                return a47.e(g27Var, f17Var, i, x37Var, new kf(g27Var, f17Var, i, (byte) 9));
        }
    }
}
