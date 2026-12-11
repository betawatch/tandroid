// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class c55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z04 b;
    public final /* synthetic */ int c;

    public /* synthetic */ c55(z04 z04Var, int i, byte b) {
        this.a = b;
        this.b = z04Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        z04 z04Var = this.b;
        switch (b) {
            case 0:
                p17 p17Var = ((e55) ((wo3) z04Var.f).d).d;
                if (p17Var != null) {
                    p17Var.j(i);
                    break;
                }
                break;
            default:
                p17 p17Var2 = ((e55) ((wo3) z04Var.f).d).d;
                if (p17Var2 != null) {
                    p17Var2.k(i);
                    break;
                }
                break;
        }
    }
}
