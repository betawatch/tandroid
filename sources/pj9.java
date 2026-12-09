// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sj9 b;

    public /* synthetic */ pj9(sj9 sj9Var, byte b) {
        this.a = b;
        this.b = sj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sj9 sj9Var = this.b;
        switch (b) {
            case 0:
                int i = sj9Var.a;
                tj9 tj9Var = sj9Var.w;
                if (i != 0) {
                    tj9Var.onBackPressed();
                    break;
                } else {
                    tj9Var.dismiss();
                    break;
                }
            default:
                bm.H3(sj9Var.n.d);
                break;
        }
    }
}
