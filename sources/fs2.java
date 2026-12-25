// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class fs2 implements ks7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r28 e;

    public /* synthetic */ fs2(r28 r28Var, ef efVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = r28Var;
        this.b = efVar;
        this.c = j;
        this.d = z;
    }

    @Override // ks7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ef efVar = this.b;
        r28 r28Var = this.e;
        switch (b) {
            case 0:
                hs2 hs2Var = (hs2) r28Var;
                efVar.dismiss();
                if (j != 0) {
                    hs2Var.b = -j;
                    hs2Var.c = hs2Var.getMessagesController().O0(Long.valueOf(j));
                    hs2Var.h0(j2, z);
                    break;
                }
                break;
            default:
                ot2 ot2Var = (ot2) r28Var;
                efVar.dismiss();
                if (j != 0) {
                    ot2Var.B0(cq7.w1(ot2Var.a).O0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
