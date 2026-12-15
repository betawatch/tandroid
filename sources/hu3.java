// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class hu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju3 b;
    public final /* synthetic */ ku3 c;

    public /* synthetic */ hu3(ju3 ju3Var, ku3 ku3Var, byte b) {
        this.a = b;
        this.b = ju3Var;
        this.c = ku3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku3 ku3Var = this.c;
        ju3 ju3Var = this.b;
        switch (b) {
            case 0:
                ku3Var.I(ju3Var.a, ju3Var.b);
                break;
            default:
                ku3Var.y(ju3Var.a, ju3Var.b);
                break;
        }
    }
}
