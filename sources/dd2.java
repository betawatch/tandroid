// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd2 b;

    public /* synthetic */ dd2(pd2 pd2Var, byte b) {
        this.a = b;
        this.b = pd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd2 pd2Var = this.b;
        switch (b) {
            case 0:
                pd2Var.g0 = true;
                pd2Var.q0();
                break;
            case 1:
                pd2Var.b0 = pd2Var.getMessagesController().O0(Long.valueOf(pd2Var.d0));
                pd2Var.n0();
                break;
            case 2:
                pd2Var.p0(false);
                break;
            case 3:
                pd2Var.g0 = true;
                if (pd2Var.b.length() > 0) {
                    pd2Var.k0(pd2Var.b.getText().toString());
                }
                pd2Var.q0();
                break;
            case 4:
                pd2Var.n0();
                break;
            default:
                pd2Var.p0(true);
                break;
        }
    }
}
