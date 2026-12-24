// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class rc7 implements zc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc7 b;

    public /* synthetic */ rc7(zc7 zc7Var, byte b) {
        this.a = b;
        this.b = zc7Var;
    }

    @Override // zc7
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        byte b = this.a;
        zc7 zc7Var = this.b;
        switch (b) {
            case 0:
                if (ib7Var != null) {
                    throw new ClassCastException();
                }
                cd7.e(null, ha7Var, i, zc7Var, new ri((Object) ha7Var, i, (byte) 14));
                throw null;
            default:
                return cd7.e(ib7Var, ha7Var, i, zc7Var, new xg(ib7Var, ha7Var, i, (byte) 9));
        }
    }
}
