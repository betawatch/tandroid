// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ lc6(sc6 sc6Var, String str, byte b) {
        this.a = b;
        this.b = sc6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    sc6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    sc6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    sc6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    sc6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (sc6Var.a()) {
                    sc6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    sc6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    sc6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    sc6Var.y("emailRow");
                    break;
                }
                break;
            default:
                sc6Var.x(str);
                break;
        }
    }
}
