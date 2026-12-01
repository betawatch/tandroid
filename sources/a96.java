// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i96 b;
    public final /* synthetic */ String c;

    public /* synthetic */ a96(i96 i96Var, String str, byte b) {
        this.a = b;
        this.b = i96Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        i96 i96Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    i96Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    i96Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    i96Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    i96Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                i96Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    i96Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    i96Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    i96Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (i96Var.a()) {
                    i96Var.w(str);
                    break;
                }
                break;
        }
    }
}
