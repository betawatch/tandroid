// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ go2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ao2(go2 go2Var, long j, byte b) {
        this.a = b;
        this.b = go2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        go2 go2Var = this.b;
        switch (b) {
            case 0:
                go2Var.f0(j);
                break;
            default:
                go2Var.presentFragment(wu1.ra(j));
                break;
        }
    }
}
