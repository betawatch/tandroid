// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw7 b;

    public /* synthetic */ aw7(gw7 gw7Var, byte b) {
        this.a = b;
        this.b = gw7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gw7 gw7Var = this.b;
        switch (b) {
            case 0:
                gw7Var.dismiss();
                break;
            case 1:
                gw7Var.X0(true, false);
                break;
            default:
                gw7Var.X0(true, false);
                break;
        }
    }
}
