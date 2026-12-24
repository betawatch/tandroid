// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ntc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ zob b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ntc(zob zobVar, int i, long j) {
        this.b = zobVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        zob zobVar = this.b;
        switch (b) {
            case 0:
                qtc qtcVar = (qtc) zobVar.c;
                String str = spc.a;
                uc3 uc3Var = ((j94) qtcVar).a.s;
                ok R = uc3Var.R((f77) uc3Var.d.e);
                uc3Var.V(R, 1018, new qc3(R, i, j));
                break;
            default:
                qtc qtcVar2 = (qtc) zobVar.c;
                String str2 = spc.a;
                uc3 uc3Var2 = ((j94) qtcVar2).a.s;
                ok R2 = uc3Var2.R((f77) uc3Var2.d.e);
                uc3Var2.V(R2, 1021, new qc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ ntc(zob zobVar, long j, int i) {
        this.b = zobVar;
        this.c = j;
        this.d = i;
    }
}
