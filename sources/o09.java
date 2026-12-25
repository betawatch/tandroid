// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class o09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r09 b;

    public /* synthetic */ o09(r09 r09Var, byte b) {
        this.a = b;
        this.b = r09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r09 r09Var = this.b;
        switch (b) {
            case 0:
                r09Var.invalidate();
                break;
            default:
                yi9 yi9Var = r09Var.L;
                yi9Var.getAnimatedDrawable().J(0, true, false);
                yi9Var.d();
                break;
        }
    }
}
