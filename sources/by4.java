// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class by4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy4 b;
    public final /* synthetic */ gfc c;

    public /* synthetic */ by4(vy4 vy4Var, gfc gfcVar, byte b) {
        this.a = b;
        this.b = vy4Var;
        this.c = gfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gfc gfcVar = this.c;
        vy4 vy4Var = this.b;
        switch (b) {
            case 0:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                vy4Var.dismiss();
                break;
            case 1:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                vy4Var.dismiss();
                break;
            default:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.FALSE);
                }
                vy4Var.dismiss();
                break;
        }
    }
}
