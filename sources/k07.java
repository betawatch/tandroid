// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class k07 implements t07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t07 b;

    public /* synthetic */ k07(t07 t07Var, byte b) {
        this.a = b;
        this.b = t07Var;
    }

    @Override // t07
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        byte b = this.a;
        t07 t07Var = this.b;
        switch (b) {
            case 0:
                if (cz6Var != null) {
                    throw new ClassCastException();
                }
                w07.e(null, by6Var, i, t07Var, new vg((Object) by6Var, i, (byte) 14));
                throw null;
            default:
                return w07.e(cz6Var, by6Var, i, t07Var, new af(cz6Var, by6Var, i, (byte) 9));
        }
    }
}
