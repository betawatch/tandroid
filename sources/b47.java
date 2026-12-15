// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class b47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r47 b;

    public /* synthetic */ b47(r47 r47Var, byte b) {
        this.a = b;
        this.b = r47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r47 r47Var = this.b;
        switch (b) {
            case 0:
                r47Var.m0(new b47(r47Var, (byte) 1));
                break;
            default:
                r47Var.p0();
                break;
        }
    }
}
