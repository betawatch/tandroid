// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class j96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p96 b;
    public final /* synthetic */ String c;

    public /* synthetic */ j96(p96 p96Var, String str, byte b) {
        this.a = b;
        this.b = p96Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        p96 p96Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    p96Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    p96Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    p96Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    p96Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (p96Var.a()) {
                    p96Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    p96Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    p96Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    p96Var.y("emailRow");
                    break;
                }
                break;
            default:
                p96Var.x(str);
                break;
        }
    }
}
