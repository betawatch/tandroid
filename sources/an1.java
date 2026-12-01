// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ fz9 c;
    public final /* synthetic */ String d;

    public /* synthetic */ an1(ov1 ov1Var, fz9 fz9Var, String str, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = fz9Var;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        fz9 fz9Var = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ve6.M0(2131746054, null)).j();
                break;
            case 1:
                ov1Var.getClass();
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ve6.M0(2131742844, null)).j();
                break;
            case 2:
                fz9Var.dismiss();
                gl.g(str);
                p31.b0(ov1Var).i(ve6.M0(2131752526, null)).j();
                break;
            default:
                fz9Var.dismiss();
                gl.g("@".concat(str));
                p31.b0(ov1Var).i(ve6.M0(2131743312, null)).j();
                break;
        }
    }
}
