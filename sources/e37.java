// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
