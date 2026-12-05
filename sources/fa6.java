// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ fa6(na6 na6Var, String str, byte b) {
        this.a = b;
        this.b = na6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    na6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    na6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    na6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    na6Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                na6Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    na6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    na6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    na6Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (na6Var.a()) {
                    na6Var.w(str);
                    break;
                }
                break;
        }
    }
}
