// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rp2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ rp2(xp2 xp2Var, long j, byte b) {
        this.a = b;
        this.b = xp2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        xp2 xp2Var = this.b;
        switch (b) {
            case 0:
                xp2Var.a0(j);
                break;
            default:
                xp2Var.presentFragment(kw1.ga(j));
                break;
        }
    }
}
