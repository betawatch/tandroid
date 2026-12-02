// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ap2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ uo2(ap2 ap2Var, long j, byte b) {
        this.a = b;
        this.b = ap2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        ap2 ap2Var = this.b;
        switch (b) {
            case 0:
                ap2Var.a0(j);
                break;
            default:
                ap2Var.presentFragment(ov1.ga(j));
                break;
        }
    }
}
