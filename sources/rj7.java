// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj7 b;

    public /* synthetic */ rj7(zj7 zj7Var, byte b) {
        this.a = b;
        this.b = zj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zj7 zj7Var = this.b;
        switch (b) {
            case 0:
                zj7Var.dismiss();
                break;
            case 1:
                zj7Var.c1(true, false);
                break;
            default:
                zj7Var.c1(true, false);
                break;
        }
    }
}
