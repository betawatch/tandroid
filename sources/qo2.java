// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qo2 implements qi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ jr7 e;

    public /* synthetic */ qo2(jr7 jr7Var, hd hdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = jr7Var;
        this.b = hdVar;
        this.c = j;
        this.d = z;
    }

    @Override // qi7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        hd hdVar = this.b;
        jr7 jr7Var = this.e;
        switch (b) {
            case 0:
                to2 to2Var = (to2) jr7Var;
                hdVar.dismiss();
                if (j != 0) {
                    to2Var.b = -j;
                    to2Var.c = to2Var.getMessagesController().M0(Long.valueOf(j));
                    to2Var.Z(j2, z);
                    break;
                }
                break;
            default:
                aq2 aq2Var = (aq2) jr7Var;
                hdVar.dismiss();
                if (j != 0) {
                    aq2Var.A0(fg7.s1(aq2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
