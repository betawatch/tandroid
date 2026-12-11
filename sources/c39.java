// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g39 b;
    public final /* synthetic */ int c;

    public /* synthetic */ c39(g39 g39Var, int i, byte b) {
        this.a = b;
        this.b = g39Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.b.f(i, g39Var.d.i(i));
                break;
            default:
                g39Var.b.f(i, g39Var.d.i(i));
                break;
        }
    }
}
