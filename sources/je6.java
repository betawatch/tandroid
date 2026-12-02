// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class je6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ je6(ue6 ue6Var, int i, byte b) {
        this.a = b;
        this.b = ue6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ue6 ue6Var = this.b;
        switch (b) {
            case 0:
                ue6Var.P = false;
                ue6Var.j(i);
                break;
            case 1:
                ue6Var.P = false;
                ue6Var.j(i);
                break;
            case 2:
                ue6Var.Z0(i, null, true, null);
                break;
            default:
                ue6Var.Z0(i, null, true, null);
                break;
        }
    }
}
