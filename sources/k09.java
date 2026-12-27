// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n09 b;

    public /* synthetic */ k09(n09 n09Var, byte b) {
        this.a = b;
        this.b = n09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n09 n09Var = this.b;
        switch (b) {
            case 0:
                n09Var.invalidate();
                break;
            default:
                ti9 ti9Var = n09Var.L;
                ti9Var.getAnimatedDrawable().J(0, true, false);
                ti9Var.d();
                break;
        }
    }
}
