// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class np2 implements gl7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zu7 e;

    public /* synthetic */ np2(zu7 zu7Var, de deVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = zu7Var;
        this.b = deVar;
        this.c = j;
        this.d = z;
    }

    @Override // gl7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        de deVar = this.b;
        zu7 zu7Var = this.e;
        switch (b) {
            case 0:
                qp2 qp2Var = (qp2) zu7Var;
                deVar.dismiss();
                if (j != 0) {
                    qp2Var.b = -j;
                    qp2Var.c = qp2Var.getMessagesController().M0(Long.valueOf(j));
                    qp2Var.a0(j2, z);
                    break;
                }
                break;
            default:
                xq2 xq2Var = (xq2) zu7Var;
                deVar.dismiss();
                if (j != 0) {
                    xq2Var.A0(xi7.s1(xq2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
