// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bs2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ bs2(hs2 hs2Var, long j, byte b) {
        this.a = b;
        this.b = hs2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        hs2 hs2Var = this.b;
        switch (b) {
            case 0:
                hs2Var.i0(j);
                break;
            default:
                hs2Var.presentFragment(qx1.ra(j));
                break;
        }
    }
}
