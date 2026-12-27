// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd9 b;

    public /* synthetic */ cd9(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gd9 gd9Var = this.b;
        switch (b) {
            case 0:
                if (!gd9Var.W && !gd9Var.V) {
                    gd9Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!gd9Var.W && !gd9Var.V) {
                    rn0.d(gd9Var.I, gd9Var.h);
                    gd9Var.J.d();
                    cye cyeVar = gd9Var.r;
                    cd9 cd9Var = new cd9(gd9Var, (byte) 0);
                    vxe vxeVar = cyeVar.H;
                    if (vxeVar == null) {
                        cd9Var.run();
                        break;
                    } else if (vxeVar.b == null) {
                        vxeVar.d = cd9Var;
                        break;
                    } else {
                        cd9Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
