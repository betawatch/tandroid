// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class l27 implements t27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t27 b;

    public /* synthetic */ l27(t27 t27Var, byte b) {
        this.a = b;
        this.b = t27Var;
    }

    @Override // t27
    public final Object n(c17 c17Var, b07 b07Var, int i) {
        byte b = this.a;
        t27 t27Var = this.b;
        switch (b) {
            case 0:
                if (c17Var != null) {
                    throw new ClassCastException();
                }
                w27.e(null, b07Var, i, t27Var, new vg((Object) b07Var, i, (byte) 14));
                throw null;
            default:
                return w27.e(c17Var, b07Var, i, t27Var, new af(c17Var, b07Var, i, (byte) 9));
        }
    }
}
