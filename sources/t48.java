// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t48 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o58 b;
    public final /* synthetic */ ky9 c;

    public /* synthetic */ t48(o58 o58Var, ky9 ky9Var, byte b) {
        this.a = b;
        this.b = o58Var;
        this.c = ky9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ky9 ky9Var = this.c;
        o58 o58Var = this.b;
        switch (b) {
            case 0:
                o58Var.x0(ky9Var, true);
                break;
            default:
                o58Var.v0(ky9Var);
                break;
        }
    }
}
