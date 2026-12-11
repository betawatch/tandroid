// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class g53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n43 b;
    public final /* synthetic */ yy4 c;

    public /* synthetic */ g53(n43 n43Var, yy4 yy4Var, byte b) {
        this.a = b;
        this.b = n43Var;
        this.c = yy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        n43 n43Var = this.b;
        switch (b) {
            case 0:
                n43Var.D(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new xy4("No provider data returned", (byte) 2);
                }
                n43Var.D(obj);
                break;
            default:
                n43Var.D(obj);
                break;
        }
    }
}
