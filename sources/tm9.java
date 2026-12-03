// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final /* synthetic */ class tm9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;
    public final /* synthetic */ xc9 c;

    public /* synthetic */ tm9(yn9 yn9Var, xc9 xc9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
        this.c = xc9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xc9 xc9Var = this.c;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                yn9Var.setItemAnimator(xc9Var);
                break;
            case 1:
                yn9Var.setItemAnimator(xc9Var);
                break;
            default:
                yn9Var.setItemAnimator(xc9Var);
                break;
        }
    }
}
