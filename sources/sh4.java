// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sh4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xh4 b;

    public /* synthetic */ sh4(xh4 xh4Var, byte b) {
        this.a = b;
        this.b = xh4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        xh4 xh4Var = this.b;
        switch (b) {
            case 0:
                xh4Var.a0 = false;
                xh4Var.W = true;
                xh4Var.h();
                break;
            default:
                xh4Var.post(new sh4(xh4Var, b2));
                break;
        }
    }
}
