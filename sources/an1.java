// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ gz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ an1(ov1 ov1Var, gz9 gz9Var, String str, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = gz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        gz9 gz9Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131746049, null)).j();
                break;
            case 1:
                ov1Var.getClass();
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131742839, null)).j();
                break;
            case 2:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ue6.M0(2131752526, null)).j();
                break;
            default:
                gz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(ov1Var).i(ue6.M0(2131743307, null)).j();
                break;
        }
    }
}
