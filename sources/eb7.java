// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class eb7 implements mb7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mb7 b;

    public /* synthetic */ eb7(mb7 mb7Var, byte b) {
        this.a = b;
        this.b = mb7Var;
    }

    @Override // mb7
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        byte b = this.a;
        mb7 mb7Var = this.b;
        switch (b) {
            case 0:
                if (w97Var != null) {
                    throw new ClassCastException();
                }
                pb7.e(null, v87Var, i, mb7Var, new rh((Object) v87Var, i, (byte) 15));
                throw null;
            default:
                return pb7.e(w97Var, v87Var, i, mb7Var, new xf(w97Var, v87Var, i, (byte) 9));
        }
    }
}
