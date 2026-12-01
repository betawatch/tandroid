// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
