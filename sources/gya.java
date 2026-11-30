// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gya implements gfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ wza b;
    public final /* synthetic */ int c;
    public final /* synthetic */ gfc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ gfc f;

    public /* synthetic */ gya(wza wzaVar, int i, gfc gfcVar, boolean[] zArr, gfc gfcVar2) {
        this.b = wzaVar;
        this.c = i;
        this.d = gfcVar;
        this.e = zArr;
        this.f = gfcVar2;
    }

    @Override // gfc
    public final void a(Object obj) {
        byte b = this.a;
        gfc gfcVar = this.f;
        boolean[] zArr = this.e;
        gfc gfcVar2 = this.d;
        int i = this.c;
        wza wzaVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    wzaVar.P();
                }
                if (gfcVar2 != null) {
                    gfcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (gfcVar != null) {
                    gfcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    wzaVar.P();
                }
                if (gfcVar2 != null) {
                    gfcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (gfcVar != null) {
                    gfcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ gya(wza wzaVar, boolean[] zArr, int i, gfc gfcVar, gfc gfcVar2) {
        this.b = wzaVar;
        this.e = zArr;
        this.c = i;
        this.d = gfcVar;
        this.f = gfcVar2;
    }
}
