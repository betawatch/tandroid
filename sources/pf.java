// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl7 b;

    public /* synthetic */ pf(tl7 tl7Var, byte b) {
        this.a = b;
        this.b = tl7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tl7 tl7Var = this.b;
        switch (b) {
            case 0:
                tl7Var.n(false);
                break;
            case 1:
                tl7Var.n(false);
                break;
            default:
                tl7Var.n(true);
                break;
        }
    }
}
