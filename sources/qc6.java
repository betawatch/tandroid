// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ qc6(xc6 xc6Var, String str, byte b) {
        this.a = b;
        this.b = xc6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        xc6 xc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    xc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    xc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    xc6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (xc6Var.a()) {
                    xc6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    xc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    xc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    xc6Var.y("emailRow");
                    break;
                }
                break;
            default:
                xc6Var.x(str);
                break;
        }
    }
}
