// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v22 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ i12(v22 v22Var, boolean z, byte b) {
        this.a = b;
        this.b = v22Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    v22Var.F0.setVisibility(8);
                    break;
                }
                break;
            case 1:
                if (!z) {
                    v22Var.H0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    v22Var.getClass();
                    break;
                } else {
                    v22Var.E2.setVisibility(4);
                    break;
                }
        }
    }
}
