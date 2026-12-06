// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class df2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ df2(lf2 lf2Var, long j, byte b) {
        this.a = b;
        this.b = lf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        lf2 lf2Var = this.b;
        switch (b) {
            case 0:
                lf2Var.n = j;
                lf2Var.r = true;
                lf2Var.d0();
                break;
            default:
                lf2Var.i0(j);
                break;
        }
    }
}
