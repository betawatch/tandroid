// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua7 b;

    public /* synthetic */ ta7(ua7 ua7Var, byte b) {
        this.a = b;
        this.b = ua7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ua7 ua7Var = this.b;
        switch (b) {
            case 0:
                if (ua7Var.W != -1) {
                    ru7.f(ua7Var.Y.d0.x).j(ua7Var.W);
                    ua7Var.W = -1;
                    break;
                }
                break;
            case 1:
                ua7Var.Y.i();
                break;
            default:
                if (ua7Var.W != -1) {
                    ru7.f(ua7Var.Y.d0.x).j(ua7Var.W);
                    ua7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
