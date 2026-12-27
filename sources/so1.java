// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ so1(qx1 qx1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.fa(j2, j);
                break;
            default:
                qx1Var.D9(j2, j);
                break;
        }
    }
}
