// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class cc7 implements kc7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kc7 b;

    public /* synthetic */ cc7(kc7 kc7Var, byte b) {
        this.a = b;
        this.b = kc7Var;
    }

    @Override // kc7
    public final Object j(ta7 ta7Var, s97 s97Var, int i) {
        byte b = this.a;
        kc7 kc7Var = this.b;
        switch (b) {
            case 0:
                if (ta7Var != null) {
                    throw new ClassCastException();
                }
                nc7.e(null, s97Var, i, kc7Var, new ri((Object) s97Var, i, (byte) 14));
                throw null;
            default:
                return nc7.e(ta7Var, s97Var, i, kc7Var, new xg(ta7Var, s97Var, i, (byte) 9));
        }
    }
}
