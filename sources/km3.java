// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class km3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm3 b;

    public /* synthetic */ km3(pm3 pm3Var, byte b) {
        this.a = b;
        this.b = pm3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pm3 pm3Var = this.b;
        switch (b) {
            case 0:
                pm3Var.X(false);
                break;
            default:
                pm3Var.O(true);
                break;
        }
    }
}
