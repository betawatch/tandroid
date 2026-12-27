// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ui6 b;

    public /* synthetic */ ni6(ui6 ui6Var, byte b) {
        this.a = b;
        this.b = ui6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ui6 ui6Var = this.b;
        switch (b) {
            case 0:
                f31.u(ui6Var.getParentActivity(), oo6.M0(2131745718, null));
                break;
            case 1:
                ui6Var.r.d.requestFocus();
                an.J3(ui6Var.r.d);
                break;
            default:
                ui6Var.r.d.clearFocus();
                an.x1(ui6Var.r.d);
                break;
        }
    }
}
