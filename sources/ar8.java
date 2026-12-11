// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ar8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr8 b;

    public /* synthetic */ ar8(dr8 dr8Var, byte b) {
        this.a = b;
        this.b = dr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dr8 dr8Var = this.b;
        switch (b) {
            case 0:
                dr8Var.a(true);
                break;
            default:
                dr8Var.d();
                break;
        }
    }
}
