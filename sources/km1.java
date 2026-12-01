// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class km1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ km1(ov1 ov1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.U9(j2, j);
                break;
            default:
                ov1Var.s9(j2, j);
                break;
        }
    }
}
