// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ao1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ ao1(zw1 zw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.Y9(j2, j);
                break;
            default:
                zw1Var.w9(j2, j);
                break;
        }
    }
}
