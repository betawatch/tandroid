// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ gd1(hd1 hd1Var, boolean z, byte b) {
        this.a = b;
        this.b = hd1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        hd1 hd1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    hd1Var.V0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    hd1Var.Z0.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
