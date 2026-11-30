// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                go2Var.Y(j);
                break;
            default:
                go2Var.presentFragment(cv1.ga(j));
                break;
        }
    }
}
