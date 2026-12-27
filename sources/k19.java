// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n19 b;

    public /* synthetic */ k19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                n19Var.invalidate();
                break;
            default:
                tj9 tj9Var = n19Var.L;
                tj9Var.getAnimatedDrawable().J(0, true, false);
                tj9Var.d();
                break;
        }
    }
}
