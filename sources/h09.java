// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
