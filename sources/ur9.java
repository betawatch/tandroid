// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vr9 b;

    public /* synthetic */ ur9(vr9 vr9Var, byte b) {
        this.a = b;
        this.b = vr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vr9 vr9Var = this.b;
        switch (b) {
            case 0:
                xr9 xr9Var = vr9Var.b.d;
                if (xr9Var != null) {
                    xr9Var.postRunnable(xr9Var.x);
                    break;
                }
                break;
            case 1:
                xr9 xr9Var2 = vr9Var.b.d;
                if (xr9Var2 != null) {
                    xr9Var2.postRunnable(xr9Var2.x);
                    break;
                }
                break;
            default:
                zr9 zr9Var = vr9Var.b;
                xr9 xr9Var3 = zr9Var.d;
                xr9Var3.getClass();
                xr9Var3.postRunnable(new wr9(xr9Var3, (byte) 1));
                zr9Var.d = null;
                break;
        }
    }
}
