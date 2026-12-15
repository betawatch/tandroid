// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ oc6(vc6 vc6Var, String str, byte b) {
        this.a = b;
        this.b = vc6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vc6 vc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    vc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    vc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    vc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    vc6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (vc6Var.a()) {
                    vc6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    vc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    vc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    vc6Var.y("emailRow");
                    break;
                }
                break;
            default:
                vc6Var.x(str);
                break;
        }
    }
}
