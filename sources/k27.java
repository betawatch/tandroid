// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class k27 implements s27 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s27 b;

    public /* synthetic */ k27(s27 s27Var, byte b) {
        this.a = b;
        this.b = s27Var;
    }

    @Override // s27
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        byte b = this.a;
        s27 s27Var = this.b;
        switch (b) {
            case 0:
                if (b17Var != null) {
                    throw new ClassCastException();
                }
                v27.e(null, a07Var, i, s27Var, new vg((Object) a07Var, i, (byte) 14));
                throw null;
            default:
                return v27.e(b17Var, a07Var, i, s27Var, new af(b17Var, a07Var, i, (byte) 9));
        }
    }
}
