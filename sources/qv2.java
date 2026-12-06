// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class qv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dw2 b;

    public /* synthetic */ qv2(dw2 dw2Var, byte b) {
        this.a = b;
        this.b = dw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dw2 dw2Var = this.b;
        switch (b) {
            case 0:
                dw2Var.e0();
                break;
            case 1:
                if (dw2Var.K) {
                    dw2Var.d.d.requestFocus();
                    ul.G3(dw2Var.d.d);
                    break;
                }
                break;
            default:
                dw2Var.presentFragment(gw1.ga(dw2Var.I), true);
                break;
        }
    }
}
