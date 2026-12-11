// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class np2 implements tk7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ nu7 e;

    public /* synthetic */ np2(nu7 nu7Var, ce ceVar, long j, boolean z, byte b) {
        this.a = b;
        this.e = nu7Var;
        this.b = ceVar;
        this.c = j;
        this.d = z;
    }

    @Override // tk7
    public final void run(long j) {
        byte b = this.a;
        boolean z = this.d;
        long j2 = this.c;
        ce ceVar = this.b;
        nu7 nu7Var = this.e;
        switch (b) {
            case 0:
                pp2 pp2Var = (pp2) nu7Var;
                ceVar.dismiss();
                if (j != 0) {
                    pp2Var.b = -j;
                    pp2Var.c = pp2Var.getMessagesController().M0(Long.valueOf(j));
                    pp2Var.b0(j2, z);
                    break;
                }
                break;
            default:
                wq2 wq2Var = (wq2) nu7Var;
                ceVar.dismiss();
                if (j != 0) {
                    wq2Var.A0(li7.s1(wq2Var.a).M0(Long.valueOf(j)), j2, z);
                    break;
                }
                break;
        }
    }
}
