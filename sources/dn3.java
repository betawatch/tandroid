// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn3 implements js7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq3 b;

    public /* synthetic */ dn3(eq3 eq3Var, byte b) {
        this.a = b;
        this.b = eq3Var;
    }

    @Override // js7
    public final void a(int i) {
        byte b = this.a;
        eq3 eq3Var = this.b;
        switch (b) {
            case 0:
                eq3Var.Z1 = i != 0;
                cq7.h1().edit().putBoolean("askAboutContacts", eq3Var.Z1).apply();
                eq3Var.J2(false);
                break;
            default:
                eq3Var.Z1 = i != 0;
                cq7.h1().edit().putBoolean("askAboutContacts", eq3Var.Z1).commit();
                eq3Var.J2(false);
                break;
        }
    }
}
