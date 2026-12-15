// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zq3 b;

    public /* synthetic */ qq3(zq3 zq3Var, byte b) {
        this.a = b;
        this.b = zq3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zq3 zq3Var = this.b;
        switch (b) {
            case 0:
                zq3Var.h = true;
                zq3Var.d(null);
                break;
            case 1:
                zq3Var.d(null);
                break;
            case 2:
                zq3Var.d(null);
                break;
            default:
                zq3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
