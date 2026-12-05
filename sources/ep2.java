// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class ep2 implements uj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nt7 e;

    public /* synthetic */ ep2(nt7 nt7Var, qd qdVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = nt7Var;
        this.b = qdVar;
        this.c = j;
        this.d = z;
    }

    @Override // uj7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        qd qdVar = this.b;
        nt7 nt7Var = this.e;
        switch (b) {
            case 0:
                hp2 hp2Var = (hp2) nt7Var;
                qdVar.dismiss();
                if (j != 0) {
                    hp2Var.b = -j;
                    hp2Var.c = hp2Var.getMessagesController().M0(Long.valueOf(j));
                    hp2Var.a0(j2, z);
                    break;
                }
                break;
            default:
                oq2 oq2Var = (oq2) nt7Var;
                qdVar.dismiss();
                if (j != 0) {
                    oq2Var.A0(kh7.s1(oq2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
