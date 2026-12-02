// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ts3 b;
    public final /* synthetic */ us3 c;

    public /* synthetic */ rs3(ts3 ts3Var, us3 us3Var, byte b) {
        this.a = b;
        this.b = ts3Var;
        this.c = us3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        us3 us3Var = this.c;
        ts3 ts3Var = this.b;
        switch (b) {
            case 0:
                us3Var.I(ts3Var.a, ts3Var.b);
                break;
            default:
                us3Var.y(ts3Var.a, ts3Var.b);
                break;
        }
    }
}
