// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class bn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in7 b;

    public /* synthetic */ bn7(in7 in7Var, byte b) {
        this.a = b;
        this.b = in7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        in7 in7Var = this.b;
        switch (b) {
            case 0:
                in7Var.dismiss();
                break;
            case 1:
                in7Var.W0(true, false);
                break;
            default:
                in7Var.W0(true, false);
                break;
        }
    }
}
