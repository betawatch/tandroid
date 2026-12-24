// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
