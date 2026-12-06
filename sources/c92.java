// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class c92 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw3 b;

    public /* synthetic */ c92(hw3 hw3Var, byte b) {
        this.a = b;
        this.b = hw3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hw3 hw3Var = this.b;
        switch (b) {
            case 0:
                gw3 gw3Var = hw3Var.d;
                gw3Var.requestFocus();
                ul.G3(gw3Var);
                break;
            default:
                ul.v1(hw3Var.d);
                break;
        }
    }
}
