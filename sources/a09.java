// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d09 b;

    public /* synthetic */ a09(d09 d09Var, byte b) {
        this.a = b;
        this.b = d09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d09 d09Var = this.b;
        switch (b) {
            case 0:
                d09Var.invalidate();
                break;
            default:
                ei9 ei9Var = d09Var.L;
                ei9Var.getAnimatedDrawable().J(0, true, false);
                ei9Var.d();
                break;
        }
    }
}
