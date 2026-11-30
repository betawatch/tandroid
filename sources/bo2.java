// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ho2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ bo2(ho2 ho2Var, long j, byte b) {
        this.a = b;
        this.b = ho2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ho2 ho2Var = this.b;
        switch (b) {
            case 0:
                ho2Var.Z(j);
                break;
            default:
                ho2Var.presentFragment(cv1.fa(j));
                break;
        }
    }
}
