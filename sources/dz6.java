// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class dz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz6 b;

    public /* synthetic */ dz6(uz6 uz6Var, byte b) {
        this.a = b;
        this.b = uz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uz6 uz6Var = this.b;
        switch (b) {
            case 0:
                uz6Var.m0(new dz6(uz6Var, (byte) 1));
                break;
            default:
                uz6Var.p0();
                break;
        }
    }
}
