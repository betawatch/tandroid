// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class do6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oo6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ do6(oo6 oo6Var, int i, byte b) {
        this.a = b;
        this.b = oo6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        oo6 oo6Var = this.b;
        switch (b) {
            case 0:
                oo6Var.P = false;
                oo6Var.j(i);
                break;
            case 1:
                oo6Var.P = false;
                oo6Var.j(i);
                break;
            case 2:
                oo6Var.Z0(i, null, true, null);
                break;
            default:
                oo6Var.Z0(i, null, true, null);
                break;
        }
    }
}
