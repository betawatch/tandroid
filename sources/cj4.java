// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej4 b;

    public /* synthetic */ cj4(ej4 ej4Var, byte b) {
        this.a = b;
        this.b = ej4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ej4 ej4Var = this.b;
        switch (b) {
            case 0:
                ej4Var.d();
                break;
            case 1:
                ej4Var.a();
                break;
            default:
                ej4Var.b(ej4Var.E);
                break;
        }
    }
}
