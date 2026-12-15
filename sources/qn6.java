// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm3 b;

    public /* synthetic */ qn6(sm3 sm3Var, byte b) {
        this.a = b;
        this.b = sm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sm3 sm3Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new qn6(sm3Var, (byte) 1));
                break;
            default:
                sm3Var.a("CANCELLED");
                break;
        }
    }
}
