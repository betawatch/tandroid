// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class un7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ co7 b;

    public /* synthetic */ un7(co7 co7Var, byte b) {
        this.a = b;
        this.b = co7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        co7 co7Var = this.b;
        switch (b) {
            case 0:
                co7Var.dismiss();
                break;
            case 1:
                co7Var.W0(true, false);
                break;
            default:
                co7Var.W0(true, false);
                break;
        }
    }
}
