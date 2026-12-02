// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ u96(ca6 ca6Var, String str, byte b) {
        this.a = b;
        this.b = ca6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ca6 ca6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ca6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ca6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ca6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ca6Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                ca6Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    ca6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ca6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ca6Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (ca6Var.a()) {
                    ca6Var.w(str);
                    break;
                }
                break;
        }
    }
}
