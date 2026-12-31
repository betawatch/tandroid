// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class h97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w97 b;

    public /* synthetic */ h97(w97 w97Var, byte b) {
        this.a = b;
        this.b = w97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        w97 w97Var = this.b;
        switch (b) {
            case 0:
                w97Var.l();
                break;
            case 1:
                w97Var.getClass();
                rsa.f(false);
                rsa rsaVar = w97Var.l0;
                if (rsaVar != null) {
                    rsaVar.b(w97Var.I);
                }
                pm.h3(new h97(w97Var, b2));
                break;
            case 2:
                rsa.f(false);
                rsa rsaVar2 = w97Var.l0;
                if (rsaVar2 != null) {
                    rsaVar2.b(w97Var.I);
                }
                pm.h3(new h97(w97Var, (byte) 3));
                break;
            default:
                w97Var.k();
                break;
        }
    }
}
