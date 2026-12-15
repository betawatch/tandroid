// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class px9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy9 b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ px9(cy9 cy9Var, Exception exc, byte b) {
        this.a = b;
        this.b = cy9Var;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        cy9 cy9Var = this.b;
        switch (b) {
            case 0:
                cy9Var.h(exc);
                break;
            case 1:
                cy9Var.h(exc);
                break;
            case 2:
                cy9Var.h(exc);
                break;
            default:
                cy9Var.h(exc);
                break;
        }
    }
}
