// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class f28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sdb b;

    public /* synthetic */ f28(sdb sdbVar, byte b) {
        this.a = b;
        this.b = sdbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sdb sdbVar = this.b;
        switch (b) {
            case 0:
                w28 w28Var = sdbVar.U1;
                if (w28Var != null) {
                    w28Var.D0();
                    break;
                }
                break;
            default:
                sdbVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
