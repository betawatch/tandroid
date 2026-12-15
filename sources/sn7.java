// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ un7 b;

    public /* synthetic */ sn7(un7 un7Var, byte b) {
        this.a = b;
        this.b = un7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        un7 un7Var = this.b;
        switch (b) {
            case 0:
                un7Var.A();
                break;
            case 1:
                un7Var.a();
                break;
            default:
                un7Var.p(true);
                break;
        }
    }
}
