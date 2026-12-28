// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ tc6(zc6 zc6Var, String str, byte b) {
        this.a = b;
        this.b = zc6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        zc6 zc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    zc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    zc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    zc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    zc6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if ("disable".equalsIgnoreCase(str)) {
                    zc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    zc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    zc6Var.y("emailRow");
                    break;
                }
                break;
            case 2:
                zc6Var.x(str);
                break;
            default:
                if (zc6Var.a()) {
                    zc6Var.x(str);
                    break;
                }
                break;
        }
    }
}
