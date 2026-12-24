// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u69 b;

    public /* synthetic */ q69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                if (!u69Var.T && !u69Var.S) {
                    u69Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!u69Var.T && !u69Var.S) {
                    dm0.d(u69Var.F, u69Var.h);
                    u69Var.G.d();
                    f5d f5dVar = u69Var.r;
                    q69 q69Var = new q69(u69Var, (byte) 0);
                    y4d y4dVar = f5dVar.E;
                    if (y4dVar == null) {
                        q69Var.run();
                        break;
                    } else if (y4dVar.b == null) {
                        y4dVar.d = q69Var;
                        break;
                    } else {
                        q69Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
