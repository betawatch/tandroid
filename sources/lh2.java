// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ th2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ lh2(th2 th2Var, long j, byte b) {
        this.a = b;
        this.b = th2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        th2 th2Var = this.b;
        switch (b) {
            case 0:
                th2Var.n = j;
                th2Var.r = true;
                th2Var.l0();
                break;
            default:
                th2Var.q0(j);
                break;
        }
    }
}
