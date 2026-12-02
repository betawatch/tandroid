// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qo2 implements pi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ kr7 e;

    public /* synthetic */ qo2(kr7 kr7Var, hd hdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = kr7Var;
        this.b = hdVar;
        this.c = j;
        this.d = z;
    }

    @Override // pi7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        hd hdVar = this.b;
        kr7 kr7Var = this.e;
        switch (b) {
            case 0:
                to2 to2Var = (to2) kr7Var;
                hdVar.dismiss();
                if (j != 0) {
                    to2Var.b = -j;
                    to2Var.c = to2Var.getMessagesController().M0(Long.valueOf(j));
                    to2Var.a0(j2, z);
                    break;
                }
                break;
            default:
                aq2 aq2Var = (aq2) kr7Var;
                hdVar.dismiss();
                if (j != 0) {
                    aq2Var.A0(fg7.s1(aq2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
