// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class n27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e37 b;

    public /* synthetic */ n27(e37 e37Var, byte b) {
        this.a = b;
        this.b = e37Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e37 e37Var = this.b;
        switch (b) {
            case 0:
                e37Var.m0(new n27(e37Var, (byte) 1));
                break;
            default:
                e37Var.p0();
                break;
        }
    }
}
