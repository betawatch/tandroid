// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy9 b;
    public final /* synthetic */ zn9 c;

    public /* synthetic */ rx9(uy9 uy9Var, zn9 zn9Var, byte b) {
        this.a = b;
        this.b = uy9Var;
        this.c = zn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zn9 zn9Var = this.c;
        uy9 uy9Var = this.b;
        switch (b) {
            case 0:
                uy9Var.setItemAnimator(zn9Var);
                break;
            case 1:
                uy9Var.setItemAnimator(zn9Var);
                break;
            default:
                uy9Var.setItemAnimator(zn9Var);
                break;
        }
    }
}
