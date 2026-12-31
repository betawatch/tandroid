// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z77 b;

    public /* synthetic */ ft1(hba hbaVar, z77 z77Var) {
        this.a = (byte) 2;
        this.b = z77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        fac facVar;
        byte b = this.a;
        z77 z77Var = this.b;
        switch (b) {
            case 0:
                z77Var.q = false;
                break;
            case 1:
                k9f.f(z77Var);
                break;
            case 2:
                if (z77Var != null && (facVar = z77Var.k) != null) {
                    facVar.reqId = 0;
                    break;
                }
                break;
            case 3:
                m60 m60Var = (m60) ave.Y4.remove(z77Var);
                if (m60Var != null) {
                    m60Var.i = null;
                    break;
                }
                break;
            default:
                ws7.f(z77Var.K1).k(ws7.C1, z77Var);
                break;
        }
    }

    public /* synthetic */ ft1(z77 z77Var, byte b) {
        this.a = b;
        this.b = z77Var;
    }
}
