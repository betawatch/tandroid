// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class pb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ pb6(wb6 wb6Var, String str, byte b) {
        this.a = b;
        this.b = wb6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    wb6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    wb6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    wb6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    wb6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (wb6Var.a()) {
                    wb6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    wb6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    wb6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    wb6Var.y("emailRow");
                    break;
                }
                break;
            default:
                wb6Var.x(str);
                break;
        }
    }
}
