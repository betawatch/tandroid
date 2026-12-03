// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ t96(ba6 ba6Var, String str, byte b) {
        this.a = b;
        this.b = ba6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ba6 ba6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ba6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ba6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ba6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ba6Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                ba6Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    ba6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ba6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ba6Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (ba6Var.a()) {
                    ba6Var.w(str);
                    break;
                }
                break;
        }
    }
}
