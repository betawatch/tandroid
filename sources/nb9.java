// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp0 b;
    public final /* synthetic */ db9 c;

    public /* synthetic */ nb9(sp0 sp0Var, db9 db9Var, byte b) {
        this.a = b;
        this.b = sp0Var;
        this.c = db9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db9 db9Var = this.c;
        sp0 sp0Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new nb9(sp0Var, db9Var, (byte) 1));
                break;
            default:
                sp0Var.removeView(db9Var);
                break;
        }
    }
}
