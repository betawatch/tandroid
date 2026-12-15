// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class u53 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a53 b;
    public final /* synthetic */ mz4 c;

    public /* synthetic */ u53(a53 a53Var, mz4 mz4Var, byte b) {
        this.a = b;
        this.b = a53Var;
        this.c = mz4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        a53 a53Var = this.b;
        switch (b) {
            case 0:
                a53Var.M(obj);
                break;
            case 1:
                if (obj == null) {
                    obj = new lz4("No provider data returned", (byte) 2);
                }
                a53Var.M(obj);
                break;
            default:
                a53Var.M(obj);
                break;
        }
    }
}
