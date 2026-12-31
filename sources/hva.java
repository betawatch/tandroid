// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class hva implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zxa b;
    public final /* synthetic */ q05 c;

    public /* synthetic */ hva(zxa zxaVar, q05 q05Var, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = q05Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q05 q05Var = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                if (q05Var != null) {
                    q05Var.dismiss();
                    zxaVar.P0 = true;
                }
                zxaVar.dismiss();
                break;
            default:
                if (q05Var != null) {
                    q05Var.dismiss();
                    zxaVar.P0 = true;
                }
                zxaVar.dismiss();
                break;
        }
    }
}
