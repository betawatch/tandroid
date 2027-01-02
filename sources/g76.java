// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m76 b;
    public final /* synthetic */ String c;

    public /* synthetic */ g76(m76 m76Var, String str, byte b) {
        this.a = b;
        this.b = m76Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        m76 m76Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    m76Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    m76Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    m76Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    m76Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (m76Var.a()) {
                    m76Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    m76Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    m76Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    m76Var.y("emailRow");
                    break;
                }
                break;
            default:
                m76Var.x(str);
                break;
        }
    }
}
