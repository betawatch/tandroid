// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class e37 implements m37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m37 b;

    public /* synthetic */ e37(m37 m37Var, byte b) {
        this.a = b;
        this.b = m37Var;
    }

    @Override // m37
    public final Object l(v17 v17Var, u07 u07Var, int i) {
        byte b = this.a;
        m37 m37Var = this.b;
        switch (b) {
            case 0:
                if (v17Var != null) {
                    throw new ClassCastException();
                }
                p37.e(null, u07Var, i, m37Var, new dh((Object) u07Var, i, (byte) 14));
                throw null;
            default:
                return p37.e(v17Var, u07Var, i, m37Var, new jf(v17Var, u07Var, i, (byte) 9));
        }
    }
}
