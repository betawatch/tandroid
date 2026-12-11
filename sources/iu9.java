// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class iu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku9 b;

    public /* synthetic */ iu9(ku9 ku9Var, byte b) {
        this.a = b;
        this.b = ku9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku9 ku9Var = this.b;
        switch (b) {
            case 0:
                ku9Var.g(false);
                break;
            default:
                ru7.f(ku9Var.c).k(ru7.j5, new Object[0]);
                break;
        }
    }
}
