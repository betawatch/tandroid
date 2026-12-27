// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class jc7 implements rc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc7 b;

    public /* synthetic */ jc7(rc7 rc7Var, byte b) {
        this.a = b;
        this.b = rc7Var;
    }

    @Override // rc7
    public final Object l(ab7 ab7Var, z97 z97Var, int i) {
        byte b = this.a;
        rc7 rc7Var = this.b;
        switch (b) {
            case 0:
                if (ab7Var != null) {
                    throw new ClassCastException();
                }
                uc7.e(null, z97Var, i, rc7Var, new qi((Object) z97Var, i, (byte) 14));
                throw null;
            default:
                return uc7.e(ab7Var, z97Var, i, rc7Var, new wg(ab7Var, z97Var, i, (byte) 9));
        }
    }
}
