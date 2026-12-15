// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p00 b;

    public /* synthetic */ f00(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                p00Var.onBackPressed();
                break;
            default:
                p00Var.V0();
                break;
        }
    }
}
