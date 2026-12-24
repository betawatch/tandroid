// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ko0 b;

    public /* synthetic */ go0(ko0 ko0Var, byte b) {
        this.a = b;
        this.b = ko0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ko0 ko0Var = this.b;
        switch (b) {
            case 0:
                ko0Var.dismiss();
                break;
            default:
                ko0Var.onBackPressed();
                break;
        }
    }
}
