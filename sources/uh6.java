// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ uh6(bi6 bi6Var, String str, byte b) {
        this.a = b;
        this.b = bi6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        bi6 bi6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    bi6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    bi6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    bi6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    bi6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (bi6Var.a()) {
                    bi6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    bi6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    bi6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    bi6Var.y("emailRow");
                    break;
                }
                break;
            default:
                bi6Var.x(str);
                break;
        }
    }
}
