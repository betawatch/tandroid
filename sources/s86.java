// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z86 b;

    public /* synthetic */ s86(z86 z86Var, byte b) {
        this.a = b;
        this.b = z86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        z86 z86Var = this.b;
        switch (b) {
            case 0:
                y01.u(z86Var.getParentActivity(), ve6.M0(2131745875, null));
                break;
            case 1:
                z86Var.r.d.requestFocus();
                gl.F3(z86Var.r.d);
                break;
            default:
                z86Var.r.d.clearFocus();
                gl.u1(z86Var.r.d);
                break;
        }
    }
}
