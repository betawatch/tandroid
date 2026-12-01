// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg9 b;

    public /* synthetic */ fg9(hg9 hg9Var, byte b) {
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
