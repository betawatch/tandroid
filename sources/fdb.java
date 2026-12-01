// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ldb b;

    public /* synthetic */ fdb(ldb ldbVar, byte b) {
        this.a = b;
        this.b = ldbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ldb ldbVar = this.b;
        switch (b) {
            case 0:
                ldbVar.b();
                break;
            case 1:
                gl.d3(new fdb(ldbVar, (byte) 0));
                break;
            case 2:
                ldbVar.dismiss();
                break;
            default:
                km9 km9Var = ldbVar.I;
                if (km9Var != null) {
                    km9Var.a(null);
                    ldbVar.I = null;
                }
                ldbVar.dismiss();
                break;
        }
    }
}
