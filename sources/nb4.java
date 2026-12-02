// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb4 b;

    public /* synthetic */ nb4(sb4 sb4Var, byte b) {
        this.a = b;
        this.b = sb4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        sb4 sb4Var = this.b;
        switch (b) {
            case 0:
                sb4Var.U = false;
                sb4Var.T = true;
                sb4Var.g();
                break;
            default:
                sb4Var.post(new nb4(sb4Var, b2));
                break;
        }
    }
}
