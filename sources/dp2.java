// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class dp2 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ zr7 e;

    public /* synthetic */ dp2(zr7 zr7Var, pd pdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = zr7Var;
        this.b = pdVar;
        this.c = j;
        this.d = z;
    }

    @Override // ij7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        pd pdVar = this.b;
        zr7 zr7Var = this.e;
        switch (b) {
            case 0:
                gp2 gp2Var = (gp2) zr7Var;
                pdVar.dismiss();
                if (j != 0) {
                    gp2Var.b = -j;
                    gp2Var.c = gp2Var.getMessagesController().M0(Long.valueOf(j));
                    gp2Var.a0(j2, z);
                    break;
                }
                break;
            default:
                nq2 nq2Var = (nq2) zr7Var;
                pdVar.dismiss();
                if (j != 0) {
                    nq2Var.A0(yg7.s1(nq2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
