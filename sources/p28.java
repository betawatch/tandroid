// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class p28 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oib b;

    public /* synthetic */ p28(oib oibVar, byte b) {
        this.a = b;
        this.b = oibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oib oibVar = this.b;
        switch (b) {
            case 0:
                f38 f38Var = oibVar.O1;
                if (f38Var != null) {
                    f38Var.D0();
                    break;
                }
                break;
            default:
                oibVar.e2.q1.setVisibility(8);
                break;
        }
    }
}
