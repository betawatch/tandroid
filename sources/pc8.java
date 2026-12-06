// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class pc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yc8 b;

    public /* synthetic */ pc8(yc8 yc8Var, byte b) {
        this.a = b;
        this.b = yc8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yc8 yc8Var = this.b;
        switch (b) {
            case 0:
                dd8 dd8Var = yc8Var.x;
                zc8 zc8Var = dd8Var.q1;
                if (zc8Var != null) {
                    dkb dkbVar = ((ujb) zc8Var).d;
                    dkbVar.Z0 = false;
                    dkbVar.U();
                }
                dd8Var.W0(false);
                dd8Var.H2 = true;
                dd8Var.k0.E(true);
                break;
            case 1:
                dd8 dd8Var2 = yc8Var.x;
                dd8Var2.t3 = true;
                dd8Var2.setActive(false);
                break;
            case 2:
                dd8 dd8Var3 = yc8Var.x;
                dd8Var3.t3 = true;
                dd8Var3.setActive(false);
                break;
            default:
                ((ujb) yc8Var.x.q1).g(false);
                break;
        }
    }
}
