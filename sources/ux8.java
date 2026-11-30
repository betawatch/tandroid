// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ux8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yx8 b;

    public /* synthetic */ ux8(yx8 yx8Var, byte b) {
        this.a = b;
        this.b = yx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yx8 yx8Var = this.b;
        switch (b) {
            case 0:
                if (!yx8Var.T && !yx8Var.S) {
                    yx8Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!yx8Var.T && !yx8Var.S) {
                    uk0.c(yx8Var.F, yx8Var.h);
                    yx8Var.G.d();
                    auc aucVar = yx8Var.r;
                    ux8 ux8Var = new ux8(yx8Var, (byte) 0);
                    utc utcVar = aucVar.E;
                    if (utcVar == null) {
                        ux8Var.run();
                        break;
                    } else if (utcVar.b == null) {
                        utcVar.d = ux8Var;
                        break;
                    } else {
                        ux8Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
