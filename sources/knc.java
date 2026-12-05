// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class knc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ dkb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ knc(dkb dkbVar, int i, long j) {
        this.b = dkbVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        dkb dkbVar = this.b;
        switch (b) {
            case 0:
                mnc mncVar = (mnc) dkbVar.c;
                String str = wjc.a;
                dc3 dc3Var = ((o84) mncVar).a.s;
                ck R = dc3Var.R((d47) dc3Var.d.e);
                dc3Var.V(R, 1018, new zb3(R, i, j));
                break;
            default:
                mnc mncVar2 = (mnc) dkbVar.c;
                String str2 = wjc.a;
                dc3 dc3Var2 = ((o84) mncVar2).a.s;
                ck R2 = dc3Var2.R((d47) dc3Var2.d.e);
                dc3Var2.V(R2, 1021, new zb3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ knc(dkb dkbVar, long j, int i) {
        this.b = dkbVar;
        this.c = j;
        this.d = i;
    }
}
