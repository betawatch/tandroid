// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class cr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot6 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ cr6(ot6 ot6Var, boolean z, int i, byte b) {
        this.a = b;
        this.b = ot6Var;
        this.c = z;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        boolean z = this.c;
        ot6 ot6Var = this.b;
        switch (b) {
            case 0:
                ot6Var.r0[z ? 1 : 0] = i;
                break;
            default:
                ot6Var.x0[z ? 1 : 0] = false;
                ot6Var.y0[z ? 1 : 0] = true;
                ot6Var.r0[z ? 1 : 0] = i;
                break;
        }
    }
}
