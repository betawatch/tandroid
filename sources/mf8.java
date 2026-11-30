// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qf8 b;

    public /* synthetic */ mf8(qf8 qf8Var, byte b) {
        this.a = b;
        this.b = qf8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qf8 qf8Var = this.b;
        switch (b) {
            case 0:
                qf8Var.d();
                break;
            default:
                qf8Var.f();
                break;
        }
    }
}
