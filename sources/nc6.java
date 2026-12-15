// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ nc6(uc6 uc6Var, String str, byte b) {
        this.a = b;
        this.b = uc6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        uc6 uc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    uc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    uc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    uc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    uc6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (uc6Var.a()) {
                    uc6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    uc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    uc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    uc6Var.y("emailRow");
                    break;
                }
                break;
            default:
                uc6Var.x(str);
                break;
        }
    }
}
