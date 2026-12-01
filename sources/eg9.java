// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;

    public /* synthetic */ eg9(hg9 hg9Var, byte b) {
        this.a = b;
        this.b = hg9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hg9 hg9Var = this.b;
        switch (b) {
            case 0:
                int i = hg9Var.a;
                ig9 ig9Var = hg9Var.w;
                if (i != 0) {
                    ig9Var.onBackPressed();
                    break;
                } else {
                    ig9Var.dismiss();
                    break;
                }
            default:
                gl.F3(hg9Var.n.d);
                break;
        }
    }
}
