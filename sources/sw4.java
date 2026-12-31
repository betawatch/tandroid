// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class sw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vw4 b;

    public /* synthetic */ sw4(vw4 vw4Var, byte b) {
        this.a = b;
        this.b = vw4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vw4 vw4Var = this.b;
        switch (b) {
            case 0:
                vw4Var.dismiss();
                break;
            default:
                vw4Var.z0();
                break;
        }
    }
}
