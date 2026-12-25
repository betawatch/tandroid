// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class i26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l26 b;

    public /* synthetic */ i26(l26 l26Var, byte b) {
        this.a = b;
        this.b = l26Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l26 l26Var = this.b;
        switch (b) {
            case 0:
                t31 t31Var = l26Var.A;
                if (t31Var != null) {
                    l26Var.a.g(t31Var);
                    l26Var.A = null;
                    break;
                }
                break;
            default:
                l26Var.a(null, true, null);
                break;
        }
    }
}
