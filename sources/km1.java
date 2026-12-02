// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
