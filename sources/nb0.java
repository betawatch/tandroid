// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class nb0 extends d6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb0 b;

    public /* synthetic */ nb0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override // d6
    public final void b(int i) {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                if (i == -1) {
                    yb0Var.i0();
                    break;
                }
                break;
            default:
                if (i == -1) {
                    yb0Var.i0();
                }
                if (i == 1) {
                    yb0Var.k0();
                    break;
                }
                break;
        }
    }
}
