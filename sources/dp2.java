// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dp2 implements jj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ as7 e;

    public /* synthetic */ dp2(as7 as7Var, pd pdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = as7Var;
        this.b = pdVar;
        this.c = j;
        this.d = z;
    }

    @Override // jj7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        pd pdVar = this.b;
        as7 as7Var = this.e;
        switch (b) {
            case 0:
                gp2 gp2Var = (gp2) as7Var;
                pdVar.dismiss();
                if (j != 0) {
                    gp2Var.b = -j;
                    gp2Var.c = gp2Var.getMessagesController().M0(Long.valueOf(j));
                    gp2Var.a0(j2, z);
                    break;
                }
                break;
            default:
                nq2 nq2Var = (nq2) as7Var;
                pdVar.dismiss();
                if (j != 0) {
                    nq2Var.A0(zg7.s1(nq2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
