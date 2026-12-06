// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class lv7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ lv7(xv7 xv7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = xv7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        xv7 xv7Var = this.b;
        switch (b) {
            case 0:
                xv7Var.G = j2;
                xv7Var.H = j;
                break;
            default:
                xv7Var.i(j2, j);
                break;
        }
    }
}
