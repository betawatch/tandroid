// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o89 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ sx9(o89 o89Var, Exception exc, byte b) {
        this.a = b;
        this.b = o89Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        o89 o89Var = this.b;
        switch (b) {
            case 0:
                ((cy9) o89Var.b).h(exc);
                break;
            default:
                cy9 cy9Var = (cy9) o89Var.b;
                cy9Var.m.a("recording segment interrupted in state=".concat(ms9.A(cy9Var.b0)), exc);
                int i = cy9Var.b0;
                if (i != 3) {
                    if (i == 2) {
                        cy9Var.E = true;
                        break;
                    }
                } else {
                    cy9Var.q();
                    break;
                }
                break;
        }
    }
}
