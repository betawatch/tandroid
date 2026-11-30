// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class ic6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ic6(sc6 sc6Var, int i, byte b) {
        this.a = b;
        this.b = sc6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        sc6 sc6Var = this.b;
        switch (b) {
            case 0:
                sc6Var.P = false;
                sc6Var.j(i);
                break;
            case 1:
                sc6Var.P = false;
                sc6Var.j(i);
                break;
            case 2:
                sc6Var.Z0(i, null, true, null);
                break;
            default:
                sc6Var.Z0(i, null, true, null);
                break;
        }
    }
}
