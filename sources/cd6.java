// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ cd6(jd6 jd6Var, String str, byte b) {
        this.a = b;
        this.b = jd6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        jd6 jd6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    jd6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    jd6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    jd6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    jd6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (jd6Var.a()) {
                    jd6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    jd6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    jd6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    jd6Var.y("emailRow");
                    break;
                }
                break;
            default:
                jd6Var.x(str);
                break;
        }
    }
}
