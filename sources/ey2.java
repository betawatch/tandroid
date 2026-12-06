// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ey2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty2 b;

    public /* synthetic */ ey2(ty2 ty2Var, byte b) {
        this.a = b;
        this.b = ty2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ty2 ty2Var = this.b;
        switch (b) {
            case 0:
                ty2Var.c0 = null;
                break;
            case 1:
                ty2Var.A.g0(null);
                d48 d48Var = ty2Var.C;
                if (d48Var != null) {
                    d48Var.a();
                    ty2Var.z.removeView(ty2Var.C);
                    ty2Var.C = null;
                    break;
                }
                break;
            default:
                ty2Var.Q.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(420L).setInterpolator(n63.h).start();
                break;
        }
    }
}
