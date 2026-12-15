// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y49 b;

    public /* synthetic */ u49(y49 y49Var, byte b) {
        this.a = b;
        this.b = y49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y49 y49Var = this.b;
        switch (b) {
            case 0:
                if (!y49Var.T && !y49Var.S) {
                    y49Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!y49Var.T && !y49Var.S) {
                    em0.d(y49Var.F, y49Var.h);
                    y49Var.G.d();
                    w1d w1dVar = y49Var.r;
                    u49 u49Var = new u49(y49Var, (byte) 0);
                    q1d q1dVar = w1dVar.E;
                    if (q1dVar == null) {
                        u49Var.run();
                        break;
                    } else if (q1dVar.b == null) {
                        q1dVar.d = u49Var;
                        break;
                    } else {
                        u49Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
