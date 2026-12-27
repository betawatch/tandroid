// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr9 b;

    public /* synthetic */ tr9(zr9 zr9Var, byte b) {
        this.a = b;
        this.b = zr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr9 zr9Var = this.b;
        switch (b) {
            case 0:
                yr9 yr9Var = zr9Var.a;
                if (yr9Var != null) {
                    yr9Var.H();
                    break;
                }
                break;
            case 1:
                zr9Var.c.a(zr9Var.r);
                xr9 xr9Var = zr9Var.d;
                xr9Var.getClass();
                xr9Var.postRunnable(new wr9(xr9Var, (byte) 1));
                zr9Var.d = null;
                break;
            default:
                zr9Var.c.q(zr9Var.y);
                break;
        }
    }
}
