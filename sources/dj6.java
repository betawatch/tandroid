// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dj6(kj6 kj6Var, String str, byte b) {
        this.a = b;
        this.b = kj6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    kj6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    kj6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    kj6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    kj6Var.y("fingerprintRow");
                    break;
                }
                break;
            case 1:
                if (kj6Var.a()) {
                    kj6Var.x(str);
                    break;
                }
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    kj6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    kj6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    kj6Var.y("emailRow");
                    break;
                }
                break;
            default:
                kj6Var.x(str);
                break;
        }
    }
}
