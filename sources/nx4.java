// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx4 b;

    public /* synthetic */ nx4(qx4 qx4Var, byte b) {
        this.a = b;
        this.b = qx4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qx4 qx4Var = this.b;
        switch (b) {
            case 0:
                qx4Var.dismiss();
                break;
            default:
                qx4Var.z0();
                break;
        }
    }
}
