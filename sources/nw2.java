// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nw2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx2 b;

    public /* synthetic */ nw2(cx2 cx2Var, byte b) {
        this.a = b;
        this.b = cx2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cx2 cx2Var = this.b;
        switch (b) {
            case 0:
                cx2Var.c0 = null;
                break;
            case 1:
                cx2Var.A.g0(null);
                u08 u08Var = cx2Var.C;
                if (u08Var != null) {
                    u08Var.a();
                    cx2Var.z.removeView(cx2Var.C);
                    cx2Var.C = null;
                    break;
                }
                break;
            default:
                cx2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(v43.h).start();
                break;
        }
    }
}
