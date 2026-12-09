// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qb6(xb6 xb6Var, String str, byte b) {
        this.a = b;
        this.b = xb6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xb6 xb6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    xb6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xb6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    xb6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    xb6Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                xb6Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    xb6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xb6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    xb6Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (xb6Var.a()) {
                    xb6Var.w(str);
                    break;
                }
                break;
        }
    }
}
