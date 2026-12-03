// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf9 b;

    public /* synthetic */ tf9(zf9 zf9Var, byte b) {
        this.a = b;
        this.b = zf9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zf9 zf9Var = this.b;
        switch (b) {
            case 0:
                yf9 yf9Var = zf9Var.a;
                if (yf9Var != null) {
                    yf9Var.n();
                    break;
                }
                break;
            case 1:
                zf9Var.c.a(zf9Var.r);
                xf9 xf9Var = zf9Var.d;
                xf9Var.getClass();
                xf9Var.postRunnable(new wf9(xf9Var, (byte) 1));
                zf9Var.d = null;
                break;
            default:
                zf9Var.c.q(zf9Var.y);
                break;
        }
    }
}
