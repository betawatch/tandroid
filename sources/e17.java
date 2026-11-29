// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class e17 implements m17 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m17 b;

    public /* synthetic */ e17(m17 m17Var, byte b) {
        this.a = b;
        this.b = m17Var;
    }

    @Override // m17
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        byte b = this.a;
        m17 m17Var = this.b;
        switch (b) {
            case 0:
                if (vz6Var != null) {
                    throw new ClassCastException();
                }
                p17.e(null, uy6Var, i, m17Var, new wh((Object) uy6Var, i, (byte) 14));
                throw null;
            default:
                return p17.e(vz6Var, uy6Var, i, m17Var, new cg(vz6Var, uy6Var, i, (byte) 9));
        }
    }
}
