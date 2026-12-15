// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class iq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vo9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ iq9(vo9 vo9Var, int i, byte b) {
        this.a = b;
        this.b = vo9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        vo9 vo9Var = this.b;
        switch (b) {
            case 0:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                break;
            case 1:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                break;
            case 2:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                break;
            case 3:
                vo9Var.P();
                vo9Var.setSelection(Math.min(i, vo9Var.length()));
                break;
            default:
                vo9Var.P();
                vo9Var.setSelection(Math.max(0, Math.min(i, vo9Var.length())));
                break;
        }
    }
}
