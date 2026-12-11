// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class pt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rt6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ pt6(rt6 rt6Var, int i, byte b) {
        this.a = b;
        this.b = rt6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rt6 rt6Var = this.b;
        switch (b) {
            case 0:
                try {
                    rt6Var.b.o(i);
                    break;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    rt6Var.b.o(i);
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 2:
                try {
                    rt6Var.b.o(i);
                    break;
                } catch (Exception e3) {
                    lf4.g(e3, true);
                    return;
                }
            default:
                try {
                    rt6Var.b.o(i);
                    break;
                } catch (Exception e4) {
                    lf4.g(e4, true);
                }
        }
    }
}
