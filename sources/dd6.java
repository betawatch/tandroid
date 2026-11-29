// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class dd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dd6(nd6 nd6Var, int i, byte b) {
        this.a = b;
        this.b = nd6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        nd6 nd6Var = this.b;
        switch (b) {
            case 0:
                nd6Var.P = false;
                nd6Var.j(i);
                break;
            case 1:
                nd6Var.P = false;
                nd6Var.j(i);
                break;
            case 2:
                nd6Var.Z0(i, null, true, null);
                break;
            default:
                nd6Var.Z0(i, null, true, null);
                break;
        }
    }
}
