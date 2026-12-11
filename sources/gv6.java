// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class gv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ gv6(rx6 rx6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = rx6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        rx6 rx6Var = this.b;
        switch (b) {
            case 0:
                rx6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                rx6Var.x0[z ? 1 : 0] = false;
                rx6Var.y0[z ? 1 : 0] = true;
                rx6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
