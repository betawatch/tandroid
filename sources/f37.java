// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class f37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w37 b;

    public /* synthetic */ f37(w37 w37Var, byte b) {
        this.a = b;
        this.b = w37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w37 w37Var = this.b;
        switch (b) {
            case 0:
                w37Var.m0(new f37(w37Var, (byte) 1));
                break;
            default:
                w37Var.p0();
                break;
        }
    }
}
