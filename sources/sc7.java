// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class sc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc7 b;

    public /* synthetic */ sc7(tc7 tc7Var, byte b) {
        this.a = b;
        this.b = tc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tc7 tc7Var = this.b;
        switch (b) {
            case 0:
                if (tc7Var.W != -1) {
                    ex7.f(tc7Var.Y.g0.x).j(tc7Var.W);
                    tc7Var.W = -1;
                    break;
                }
                break;
            case 1:
                tc7Var.Y.i();
                break;
            default:
                if (tc7Var.W != -1) {
                    ex7.f(tc7Var.Y.g0.x).j(tc7Var.W);
                    tc7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
