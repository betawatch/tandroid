// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class pt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yt7 b;

    public /* synthetic */ pt7(yt7 yt7Var, byte b) {
        this.a = b;
        this.b = yt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yt7 yt7Var = this.b;
        switch (b) {
            case 0:
            case 2:
                yt7Var.c();
                break;
            case 1:
                yt7Var.getClass();
                yt7Var.i = new pt7(yt7Var, (byte) 2);
                break;
            default:
                yt7Var.o();
                break;
        }
    }
}
