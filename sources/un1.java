// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn1 b;

    public /* synthetic */ un1(yn1 yn1Var, byte b) {
        this.a = b;
        this.b = yn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yn1 yn1Var = this.b;
        switch (b) {
            case 0:
                vn1 vn1Var = yn1Var.o0;
                if (vn1Var != null) {
                    vn1Var.w0(yn1Var);
                    break;
                }
                break;
            default:
                yn1Var.requestLayout();
                break;
        }
    }
}
