// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hg8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg8 b;

    public /* synthetic */ hg8(qg8 qg8Var, byte b) {
        this.a = b;
        this.b = qg8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qg8 qg8Var = this.b;
        switch (b) {
            case 0:
                vg8 vg8Var = qg8Var.x;
                rg8 rg8Var = vg8Var.r1;
                if (rg8Var != null) {
                    qob qobVar = ((hob) rg8Var).d;
                    qobVar.Z0 = false;
                    qobVar.U();
                }
                vg8Var.W0(false);
                vg8Var.I2 = true;
                vg8Var.l0.E(true);
                break;
            case 1:
                vg8 vg8Var2 = qg8Var.x;
                vg8Var2.u3 = true;
                vg8Var2.setActive(false);
                break;
            case 2:
                vg8 vg8Var3 = qg8Var.x;
                vg8Var3.u3 = true;
                vg8Var3.setActive(false);
                break;
            default:
                ((hob) qg8Var.x.r1).g(false);
                break;
        }
    }
}
