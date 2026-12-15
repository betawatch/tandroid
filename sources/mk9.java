// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ok9 b;

    public /* synthetic */ mk9(ok9 ok9Var, byte b) {
        this.a = b;
        this.b = ok9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ok9 ok9Var = this.b;
        switch (b) {
            case 0:
                int i = ok9Var.a;
                pk9 pk9Var = ok9Var.w;
                if (i != 0) {
                    pk9Var.onBackPressed();
                    break;
                } else {
                    pk9Var.dismiss();
                    break;
                }
            default:
                bm.H3(ok9Var.n.d);
                break;
        }
    }
}
