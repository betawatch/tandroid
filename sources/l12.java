// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ l12(b32 b32Var, boolean z, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    b32Var.C0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    b32Var.E0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    b32Var.getClass();
                    break;
                } else {
                    b32Var.B2.setVisibility(4);
                    break;
                }
        }
    }
}
