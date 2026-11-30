// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ qd2(yd2 yd2Var, long j, byte b) {
        this.a = b;
        this.b = yd2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.n = j;
                yd2Var.r = true;
                yd2Var.b0();
                break;
            default:
                yd2Var.g0(j);
                break;
        }
    }
}
