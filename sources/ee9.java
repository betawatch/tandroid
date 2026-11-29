// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ee9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge9 b;

    public /* synthetic */ ee9(ge9 ge9Var, byte b) {
        this.a = b;
        this.b = ge9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ge9 ge9Var = this.b;
        switch (b) {
            case 0:
                int i = ge9Var.a;
                he9 he9Var = ge9Var.w;
                if (i != 0) {
                    he9Var.onBackPressed();
                    break;
                } else {
                    he9Var.dismiss();
                    break;
                }
            default:
                hm.E3(ge9Var.n.d);
                break;
        }
    }
}
