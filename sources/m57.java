// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m57 implements u57 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u57 b;

    public /* synthetic */ m57(u57 u57Var, byte b) {
        this.a = b;
        this.b = u57Var;
    }

    @Override // u57
    public final Object k(e47 e47Var, b37 b37Var, int i) {
        byte b = this.a;
        u57 u57Var = this.b;
        switch (b) {
            case 0:
                if (e47Var != null) {
                    throw new ClassCastException();
                }
                x57.e(null, b37Var, i, u57Var, new qh((Object) b37Var, i, (byte) 13));
                throw null;
            default:
                return x57.e(e47Var, b37Var, i, u57Var, new wf(e47Var, b37Var, i, (byte) 9));
        }
    }
}
