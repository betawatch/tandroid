// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class dp9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gp9 b;

    public /* synthetic */ dp9(gp9 gp9Var, byte b) {
        this.a = b;
        this.b = gp9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gp9 gp9Var = this.b;
        switch (b) {
            case 0:
                gp9Var.g(false);
                break;
            default:
                ep7.f(gp9Var.c).k(ep7.h5, new Object[0]);
                break;
        }
    }
}
