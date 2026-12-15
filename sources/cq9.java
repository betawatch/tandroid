// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mr9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cq9(mr9 mr9Var, int i, byte b) {
        this.a = b;
        this.b = mr9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        mr9 mr9Var = this.b;
        switch (b) {
            case 0:
                mr9Var.l4(i);
                break;
            case 1:
                mr9Var.k4(i);
                break;
            case 2:
                mr9Var.m4(i);
                break;
            default:
                mr9Var.scrollBy(0, i);
                break;
        }
    }
}
