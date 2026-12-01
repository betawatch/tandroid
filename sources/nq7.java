// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq7 b;
    public final /* synthetic */ gz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ nq7(qq7 qq7Var, gz9 gz9Var, String str, byte b) {
        this.a = b;
        this.b = qq7Var;
        this.c = gz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        gz9 gz9Var = this.c;
        qq7 qq7Var = this.b;
        switch (b) {
            case 0:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(qq7Var.a).i(ue6.M0(2131742842, null)).j();
                break;
            case 1:
                qq7Var.getClass();
                gz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(qq7Var.a).i(ue6.M0(2131743310, null)).j();
                break;
            case 2:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(qq7Var.a).i(ue6.M0(2131752526, null)).j();
                break;
            default:
                gz9Var.dismiss();
                gl.g(str);
                p31.b0(qq7Var.a).i(ue6.M0(2131746052, null)).j();
                break;
        }
    }
}
