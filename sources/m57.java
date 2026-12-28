// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class m57 implements u57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u57 b;

    public /* synthetic */ m57(u57 u57Var, byte b) {
        this.a = b;
        this.b = u57Var;
    }

    @Override // u57
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        byte b = this.a;
        u57 u57Var = this.b;
        switch (b) {
            case 0:
                if (d47Var != null) {
                    throw new ClassCastException();
                }
                x57.e(null, c37Var, i, u57Var, new oi((Object) c37Var, i, (byte) 14));
                throw null;
            default:
                return x57.e(d47Var, c37Var, i, u57Var, new tg(d47Var, c37Var, i, (byte) 9));
        }
    }
}
