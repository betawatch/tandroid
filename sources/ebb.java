// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ebb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kbb b;

    public /* synthetic */ ebb(kbb kbbVar, byte b) {
        this.a = b;
        this.b = kbbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kbb kbbVar = this.b;
        switch (b) {
            case 0:
                kbbVar.b();
                break;
            case 1:
                pm.h3(new ebb(kbbVar, (byte) 0));
                break;
            case 2:
                kbbVar.dismiss();
                break;
            default:
                pk9 pk9Var = kbbVar.L;
                if (pk9Var != null) {
                    pk9Var.a(null);
                    kbbVar.L = null;
                }
                kbbVar.dismiss();
                break;
        }
    }
}
