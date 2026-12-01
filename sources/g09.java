// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k09 b;

    public /* synthetic */ g09(k09 k09Var, byte b) {
        this.a = b;
        this.b = k09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k09 k09Var = this.b;
        switch (b) {
            case 0:
                if (!k09Var.T && !k09Var.S) {
                    k09Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!k09Var.T && !k09Var.S) {
                    fl0.d(k09Var.F, k09Var.h);
                    k09Var.G.d();
                    owc owcVar = k09Var.r;
                    g09 g09Var = new g09(k09Var, (byte) 0);
                    iwc iwcVar = owcVar.E;
                    if (iwcVar == null) {
                        g09Var.run();
                        break;
                    } else if (iwcVar.b == null) {
                        iwcVar.d = g09Var;
                        break;
                    } else {
                        g09Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
