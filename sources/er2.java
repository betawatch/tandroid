// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class er2 implements mr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r18 e;

    public /* synthetic */ er2(r18 r18Var, ee eeVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = r18Var;
        this.b = eeVar;
        this.c = j;
        this.d = z;
    }

    @Override // mr7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ee eeVar = this.b;
        r18 r18Var = this.e;
        switch (b) {
            case 0:
                gr2 gr2Var = (gr2) r18Var;
                eeVar.dismiss();
                if (j != 0) {
                    gr2Var.b = -j;
                    gr2Var.c = gr2Var.getMessagesController().M0(Long.valueOf(j));
                    gr2Var.h0(j2, z);
                    break;
                }
                break;
            default:
                ns2 ns2Var = (ns2) r18Var;
                eeVar.dismiss();
                if (j != 0) {
                    ns2Var.A0(ep7.s1(ns2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
