// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c86 b;
    public final /* synthetic */ String c;

    public /* synthetic */ u76(c86 c86Var, String str, byte b) {
        this.a = b;
        this.b = c86Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    c86Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    c86Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    c86Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    c86Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                c86Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    c86Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    c86Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    c86Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (c86Var.a()) {
                    c86Var.w(str);
                    break;
                }
                break;
        }
    }
}
