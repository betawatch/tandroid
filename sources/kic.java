// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class kic implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ z9b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ kic(z9b z9bVar, int i, long j) {
        this.b = z9bVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        z9b z9bVar = this.b;
        switch (b) {
            case 0:
                mic micVar = (mic) z9bVar.c;
                String str = xec.a;
                na3 na3Var = ((w64) micVar).a.s;
                tj R = na3Var.R((z07) na3Var.d.e);
                na3Var.V(R, 1018, new ja3(R, i, j));
                break;
            default:
                mic micVar2 = (mic) z9bVar.c;
                String str2 = xec.a;
                na3 na3Var2 = ((w64) micVar2).a.s;
                tj R2 = na3Var2.R((z07) na3Var2.d.e);
                na3Var2.V(R2, 1021, new ja3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ kic(z9b z9bVar, long j, int i) {
        this.b = z9bVar;
        this.c = j;
        this.d = i;
    }
}
