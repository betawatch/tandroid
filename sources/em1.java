// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class em1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ im1 b;

    public /* synthetic */ em1(im1 im1Var, byte b) {
        this.a = b;
        this.b = im1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        im1 im1Var = this.b;
        switch (b) {
            case 0:
                fm1 fm1Var = im1Var.l0;
                if (fm1Var != null) {
                    fm1Var.J(im1Var);
                    break;
                }
                break;
            default:
                im1Var.requestLayout();
                break;
        }
    }
}
