// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df9 b;

    public /* synthetic */ bf9(df9 df9Var, byte b) {
        this.a = b;
        this.b = df9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df9 df9Var = this.b;
        switch (b) {
            case 0:
                int i = df9Var.a;
                ef9 ef9Var = df9Var.w;
                if (i != 0) {
                    ef9Var.onBackPressed();
                    break;
                } else {
                    ef9Var.dismiss();
                    break;
                }
            default:
                hl.F3(df9Var.n.d);
                break;
        }
    }
}
