// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class oc4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc4 b;

    public /* synthetic */ oc4(tc4 tc4Var, byte b) {
        this.a = b;
        this.b = tc4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        tc4 tc4Var = this.b;
        switch (b) {
            case 0:
                tc4Var.U = false;
                tc4Var.T = true;
                tc4Var.g();
                break;
            default:
                tc4Var.post(new oc4(tc4Var, b2));
                break;
        }
    }
}
