// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bya implements zec {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ zec c;
    public final /* synthetic */ gfc d;

    public /* synthetic */ bya(gfc gfcVar, boolean[] zArr, zec zecVar) {
        this.d = gfcVar;
        this.b = zArr;
        this.c = zecVar;
    }

    @Override // zec
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = this.d;
        zec zecVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (gfcVar != null) {
                    gfcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                zecVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                zecVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (gfcVar != null) {
                    gfcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bya(boolean[] zArr, zec zecVar, gfc gfcVar) {
        this.b = zArr;
        this.c = zecVar;
        this.d = gfcVar;
    }
}
