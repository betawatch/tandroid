// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm9 b;

    public /* synthetic */ jm9(lm9 lm9Var, byte b) {
        this.a = b;
        this.b = lm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lm9 lm9Var = this.b;
        switch (b) {
            case 0:
                int i = lm9Var.a;
                mm9 mm9Var = lm9Var.w;
                if (i != 0) {
                    mm9Var.onBackPressed();
                    break;
                } else {
                    mm9Var.dismiss();
                    break;
                }
            default:
                bm.I3(lm9Var.n.d);
                break;
        }
    }
}
