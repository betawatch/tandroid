// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m17 implements u17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u17 b;

    public /* synthetic */ m17(u17 u17Var, byte b) {
        this.a = b;
        this.b = u17Var;
    }

    @Override // u17
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        byte b = this.a;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                if (d07Var != null) {
                    throw new ClassCastException();
                }
                x17.e(null, cz6Var, i, u17Var, new wg((Object) cz6Var, i, (byte) 14));
                throw null;
            default:
                return x17.e(d07Var, cz6Var, i, u17Var, new bf(d07Var, cz6Var, i, (byte) 9));
        }
    }
}
