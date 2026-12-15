// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u49 b;

    public /* synthetic */ q49(u49 u49Var, byte b) {
        this.a = b;
        this.b = u49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u49 u49Var = this.b;
        switch (b) {
            case 0:
                if (!u49Var.T && !u49Var.S) {
                    u49Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!u49Var.T && !u49Var.S) {
                    em0.d(u49Var.F, u49Var.h);
                    u49Var.G.d();
                    l1d l1dVar = u49Var.r;
                    q49 q49Var = new q49(u49Var, (byte) 0);
                    f1d f1dVar = l1dVar.E;
                    if (f1dVar == null) {
                        q49Var.run();
                        break;
                    } else if (f1dVar.b == null) {
                        f1dVar.d = q49Var;
                        break;
                    } else {
                        q49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
