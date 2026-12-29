// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oy2 b;

    public /* synthetic */ ay2(oy2 oy2Var, byte b) {
        this.a = b;
        this.b = oy2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oy2 oy2Var = this.b;
        switch (b) {
            case 0:
                oy2Var.c0 = null;
                break;
            case 1:
                oy2Var.A.e0(null);
                d88 d88Var = oy2Var.C;
                if (d88Var != null) {
                    d88Var.a();
                    oy2Var.z.removeView(oy2Var.C);
                    oy2Var.C = null;
                    break;
                }
                break;
            default:
                oy2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(i63.h).start();
                break;
        }
    }
}
