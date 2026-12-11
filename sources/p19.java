// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class p19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z19 b;

    public /* synthetic */ p19(z19 z19Var, byte b) {
        this.a = b;
        this.b = z19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z19 z19Var = this.b;
        switch (b) {
            case 0:
                z19Var.c();
                break;
            case 1:
                z19Var.d();
                break;
            case 2:
                z19Var.g(false);
                break;
            default:
                z19Var.e();
                break;
        }
    }
}
