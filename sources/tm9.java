// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn9 b;
    public final /* synthetic */ xc9 c;

    public /* synthetic */ tm9(xn9 xn9Var, xc9 xc9Var, byte b) {
        this.a = b;
        this.b = xn9Var;
        this.c = xc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc9 xc9Var = this.c;
        xn9 xn9Var = this.b;
        switch (b) {
            case 0:
                xn9Var.setItemAnimator(xc9Var);
                break;
            case 1:
                xn9Var.setItemAnimator(xc9Var);
                break;
            default:
                xn9Var.setItemAnimator(xc9Var);
                break;
        }
    }
}
