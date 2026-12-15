// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h35 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ f35(h35 h35Var, boolean z, byte b) {
        this.a = b;
        this.b = h35Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        h35 h35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    h35Var.H.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    h35Var.w.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
