// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class bx7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ bx7(mx7 mx7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = mx7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        mx7 mx7Var = this.b;
        switch (b) {
            case 0:
                mx7Var.G = j2;
                mx7Var.H = j;
                break;
            default:
                mx7Var.i(j2, j);
                break;
        }
    }
}
