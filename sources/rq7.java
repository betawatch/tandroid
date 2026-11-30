// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class rq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ rq7(dr7 dr7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = dr7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        dr7 dr7Var = this.b;
        switch (b) {
            case 0:
                dr7Var.G = j2;
                dr7Var.H = j;
                break;
            default:
                dr7Var.i(j2, j);
                break;
        }
    }
}
