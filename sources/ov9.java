// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ov9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qv9 b;

    public /* synthetic */ ov9(qv9 qv9Var, byte b) {
        this.a = b;
        this.b = qv9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qv9 qv9Var = this.b;
        switch (b) {
            case 0:
                qv9Var.g(false);
                break;
            default:
                ov7.f(qv9Var.c).k(ov7.j5, new Object[0]);
                break;
        }
    }
}
