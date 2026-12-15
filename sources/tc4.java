// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd4 b;

    public /* synthetic */ tc4(fd4 fd4Var, byte b) {
        this.a = b;
        this.b = fd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fd4 fd4Var = this.b;
        switch (b) {
            case 0:
                fd4Var.C();
                break;
            default:
                fd4Var.requestLayout();
                break;
        }
    }
}
