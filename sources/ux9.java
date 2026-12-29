// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class ux9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx9 b;

    public /* synthetic */ ux9(yx9 yx9Var, byte b) {
        this.a = b;
        this.b = yx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx9 yx9Var = this.b;
        switch (b) {
            case 0:
                if (yx9Var.W0) {
                    try {
                        if (yx9Var.Z == null) {
                            yx9Var.Z = new jb6();
                        }
                        if (yx9Var.p && yx9Var.Y == null) {
                            yx9Var.Y = new jy9();
                        }
                        if (yx9Var.a0 == null) {
                            yx9Var.a0 = new tz9();
                            break;
                        }
                    } catch (RuntimeException e) {
                        yx9Var.z(e);
                        return;
                    }
                }
                break;
            case 1:
                yx9Var.j();
                break;
            case 2:
                yx9Var.L1 = 0L;
                yx9Var.I();
                break;
            case 3:
                yx9Var.j2 = false;
                if (yx9Var.W0) {
                    if (yx9Var.N0 && yx9Var.z0 != 0) {
                        yx9Var.j();
                        break;
                    } else if (yx9Var.d0 != 0) {
                        yx9Var.g();
                        yx9Var.s();
                        break;
                    }
                }
                break;
            case 4:
                yx9Var.I();
                break;
            default:
                if (yx9Var.z0 != 0) {
                    yx9Var.y0 = true;
                    break;
                }
                break;
        }
    }
}
