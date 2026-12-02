// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv3 b;

    public /* synthetic */ k82(hv3 hv3Var, byte b) {
        this.a = b;
        this.b = hv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hv3 hv3Var = this.b;
        switch (b) {
            case 0:
                gv3 gv3Var = hv3Var.d;
                gv3Var.requestFocus();
                gl.F3(gv3Var);
                break;
            default:
                gl.u1(hv3Var.d);
                break;
        }
    }
}
