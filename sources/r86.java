// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y86 b;

    public /* synthetic */ r86(y86 y86Var, byte b) {
        this.a = b;
        this.b = y86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y86 y86Var = this.b;
        switch (b) {
            case 0:
                y01.u(y86Var.getParentActivity(), ue6.M0(2131745870, null));
                break;
            case 1:
                y86Var.r.d.requestFocus();
                gl.F3(y86Var.r.d);
                break;
            default:
                y86Var.r.d.clearFocus();
                gl.u1(y86Var.r.d);
                break;
        }
    }
}
