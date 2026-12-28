// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class aw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ew9 b;

    public /* synthetic */ aw9(ew9 ew9Var, byte b) {
        this.a = b;
        this.b = ew9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ew9 ew9Var = this.b;
        switch (b) {
            case 0:
                if (ew9Var.W0) {
                    try {
                        if (ew9Var.Z == null) {
                            ew9Var.Z = new fb6();
                        }
                        if (ew9Var.p && ew9Var.Y == null) {
                            ew9Var.Y = new pw9();
                        }
                        if (ew9Var.a0 == null) {
                            ew9Var.a0 = new ay9();
                            break;
                        }
                    } catch (RuntimeException e) {
                        ew9Var.z(e);
                        return;
                    }
                }
                break;
            case 1:
                ew9Var.j();
                break;
            case 2:
                ew9Var.L1 = 0L;
                ew9Var.I();
                break;
            case 3:
                ew9Var.j2 = false;
                if (ew9Var.W0) {
                    if (ew9Var.N0 && ew9Var.z0 != 0) {
                        ew9Var.j();
                        break;
                    } else if (ew9Var.d0 != 0) {
                        ew9Var.g();
                        ew9Var.s();
                        break;
                    }
                }
                break;
            case 4:
                ew9Var.I();
                break;
            default:
                if (ew9Var.z0 != 0) {
                    ew9Var.y0 = true;
                    break;
                }
                break;
        }
    }
}
