// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q19 b;

    public /* synthetic */ n19(q19 q19Var, byte b) {
        this.a = b;
        this.b = q19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q19 q19Var = this.b;
        switch (b) {
            case 0:
                q19Var.invalidate();
                break;
            default:
                yj9 yj9Var = q19Var.L;
                yj9Var.getAnimatedDrawable().J(0, true, false);
                yj9Var.d();
                break;
        }
    }
}
