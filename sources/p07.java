// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p07 implements x07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x07 b;

    public /* synthetic */ p07(x07 x07Var, byte b) {
        this.a = b;
        this.b = x07Var;
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        byte b = this.a;
        x07 x07Var = this.b;
        switch (b) {
            case 0:
                if (gz6Var != null) {
                    throw new ClassCastException();
                }
                a17.e(null, ey6Var, i, x07Var, new ri((Object) ey6Var, i, (byte) 14));
                throw null;
            default:
                return a17.e(gz6Var, ey6Var, i, x07Var, new xg(gz6Var, ey6Var, i, (byte) 9));
        }
    }
}
