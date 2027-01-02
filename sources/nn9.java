// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class nn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rn9 b;

    public /* synthetic */ nn9(rn9 rn9Var, byte b) {
        this.a = b;
        this.b = rn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rn9 rn9Var = this.b;
        switch (b) {
            case 0:
                if (rn9Var.W0) {
                    try {
                        if (rn9Var.Z == null) {
                            rn9Var.Z = new t56();
                        }
                        if (rn9Var.p && rn9Var.Y == null) {
                            rn9Var.Y = new bo9();
                        }
                        if (rn9Var.a0 == null) {
                            rn9Var.a0 = new mp9();
                            break;
                        }
                    } catch (RuntimeException e) {
                        rn9Var.z(e);
                        return;
                    }
                }
                break;
            case 1:
                rn9Var.j();
                break;
            case 2:
                rn9Var.L1 = 0L;
                rn9Var.I();
                break;
            case 3:
                rn9Var.j2 = false;
                if (rn9Var.W0) {
                    if (rn9Var.N0 && rn9Var.z0 != 0) {
                        rn9Var.j();
                        break;
                    } else if (rn9Var.d0 != 0) {
                        rn9Var.g();
                        rn9Var.s();
                        break;
                    }
                }
                break;
            case 4:
                rn9Var.I();
                break;
            default:
                if (rn9Var.z0 != 0) {
                    rn9Var.y0 = true;
                    break;
                }
                break;
        }
    }
}
