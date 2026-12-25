// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ bj6(ij6 ij6Var, String str, byte b) {
        this.a = b;
        this.b = ij6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ij6 ij6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ij6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ij6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ij6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ij6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (ij6Var.a()) {
                    ij6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    ij6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ij6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ij6Var.y("emailRow");
                    break;
                }
                break;
            default:
                ij6Var.x(str);
                break;
        }
    }
}
