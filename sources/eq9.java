// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class eq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hq9 b;

    public /* synthetic */ eq9(hq9 hq9Var, byte b) {
        this.a = b;
        this.b = hq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hq9 hq9Var = this.b;
        switch (b) {
            case 0:
                if (hq9Var.W != 0) {
                    hq9Var.V = true;
                    break;
                }
                break;
            default:
                hq9Var.c();
                break;
        }
    }
}
