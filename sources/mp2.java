// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class mp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sp2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ mp2(sp2 sp2Var, long j, byte b) {
        this.a = b;
        this.b = sp2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        sp2 sp2Var = this.b;
        switch (b) {
            case 0:
                sp2Var.a0(j);
                break;
            default:
                sp2Var.presentFragment(gw1.ga(j));
                break;
        }
    }
}
