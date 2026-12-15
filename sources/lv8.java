// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lv8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv8 b;

    public /* synthetic */ lv8(qv8 qv8Var, byte b) {
        this.a = b;
        this.b = qv8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qv8 qv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = qv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    break;
                }
                break;
            default:
                qv8Var.a();
                break;
        }
    }
}
