// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class to1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ to1(rx1 rx1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.fa(j2, j);
                break;
            default:
                rx1Var.D9(j2, j);
                break;
        }
    }
}
