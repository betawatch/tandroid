// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k86 b;
    public final /* synthetic */ String c;

    public /* synthetic */ d86(k86 k86Var, String str, byte b) {
        this.a = b;
        this.b = k86Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    k86Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    k86Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    k86Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    k86Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                k86Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    k86Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    k86Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    k86Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (k86Var.a()) {
                    k86Var.w(str);
                    break;
                }
                break;
        }
    }
}
