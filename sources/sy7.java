// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dz7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ sy7(dz7 dz7Var, long j, long j2, byte b) {
        this.a = b;
        this.b = dz7Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        dz7 dz7Var = this.b;
        switch (b) {
            case 0:
                dz7Var.J = j2;
                dz7Var.K = j;
                break;
            default:
                dz7Var.i(j2, j);
                break;
        }
    }
}
