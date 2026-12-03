// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class d37 implements l37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l37 b;

    public /* synthetic */ d37(l37 l37Var, byte b) {
        this.a = b;
        this.b = l37Var;
    }

    @Override // l37
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        byte b = this.a;
        l37 l37Var = this.b;
        switch (b) {
            case 0:
                if (u17Var != null) {
                    throw new ClassCastException();
                }
                o37.e(null, t07Var, i, l37Var, new dh((Object) t07Var, i, (byte) 14));
                throw null;
            default:
                return o37.e(u17Var, t07Var, i, l37Var, new jf(u17Var, t07Var, i, (byte) 9));
        }
    }
}
