// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc6 b;

    public /* synthetic */ tc6(xc6 xc6Var, byte b) {
        this.a = b;
        this.b = xc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc6 xc6Var = this.b;
        switch (b) {
            case 0:
                xc6Var.b();
                break;
            case 1:
                xc6Var.v(new m1d(), false);
                break;
            default:
                xc6Var.c();
                break;
        }
    }
}
