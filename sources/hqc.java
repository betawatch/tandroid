// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class hqc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ugc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ hqc(ugc ugcVar, int i, long j) {
        this.b = ugcVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ugc ugcVar = this.b;
        switch (b) {
            case 0:
                jqc jqcVar = (jqc) ugcVar.c;
                String str = smc.a;
                zc3 zc3Var = ((m94) jqcVar).a.s;
                ok R = zc3Var.R((c67) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                break;
            default:
                jqc jqcVar2 = (jqc) ugcVar.c;
                String str2 = smc.a;
                zc3 zc3Var2 = ((m94) jqcVar2).a.s;
                ok R2 = zc3Var2.R((c67) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ hqc(ugc ugcVar, long j, int i) {
        this.b = ugcVar;
        this.c = j;
        this.d = i;
    }
}
