// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm1 b;

    public /* synthetic */ hm1(lm1 lm1Var, byte b) {
        this.a = b;
        this.b = lm1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lm1 lm1Var = this.b;
        switch (b) {
            case 0:
                im1 im1Var = lm1Var.l0;
                if (im1Var != null) {
                    im1Var.L(lm1Var);
                    break;
                }
                break;
            default:
                lm1Var.requestLayout();
                break;
        }
    }
}
