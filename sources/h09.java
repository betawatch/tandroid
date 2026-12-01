// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class h09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l09 b;

    public /* synthetic */ h09(l09 l09Var, byte b) {
        this.a = b;
        this.b = l09Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l09 l09Var = this.b;
        switch (b) {
            case 0:
                if (!l09Var.T && !l09Var.S) {
                    l09Var.a(1.0f);
                    break;
                }
                break;
            default:
                if (!l09Var.T && !l09Var.S) {
                    fl0.d(l09Var.F, l09Var.h);
                    l09Var.G.d();
                    pwc pwcVar = l09Var.r;
                    h09 h09Var = new h09(l09Var, (byte) 0);
                    jwc jwcVar = pwcVar.E;
                    if (jwcVar == null) {
                        h09Var.run();
                        break;
                    } else if (jwcVar.b == null) {
                        jwcVar.d = h09Var;
                        break;
                    } else {
                        h09Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
