// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
