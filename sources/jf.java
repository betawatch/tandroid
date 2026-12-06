// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class jf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xj7 b;

    public /* synthetic */ jf(xj7 xj7Var, byte b) {
        this.a = b;
        this.b = xj7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xj7 xj7Var = this.b;
        switch (b) {
            case 0:
                xj7Var.i(false);
                break;
            case 1:
                xj7Var.i(false);
                break;
            default:
                xj7Var.i(true);
                break;
        }
    }
}
