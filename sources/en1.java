// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ en1(gw1 gw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.U9(j2, j);
                break;
            default:
                gw1Var.s9(j2, j);
                break;
        }
    }
}
