// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ka6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ka6(sa6 sa6Var, String str, byte b) {
        this.a = b;
        this.b = sa6Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        sa6 sa6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    sa6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    sa6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    sa6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    sa6Var.x("fingerprintRow");
                    break;
                }
                break;
            case 1:
                sa6Var.w(str);
                break;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    sa6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    sa6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    sa6Var.x("emailRow");
                    break;
                }
                break;
            default:
                if (sa6Var.a()) {
                    sa6Var.w(str);
                    break;
                }
                break;
        }
    }
}
