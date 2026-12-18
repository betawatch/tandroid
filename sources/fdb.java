// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fdb implements rvc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ rvc c;
    public final /* synthetic */ yvc d;

    public /* synthetic */ fdb(yvc yvcVar, boolean[] zArr, rvc rvcVar) {
        this.d = yvcVar;
        this.b = zArr;
        this.c = rvcVar;
    }

    @Override // rvc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        yvc yvcVar = this.d;
        rvc rvcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                rvcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                rvcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fdb(boolean[] zArr, rvc rvcVar, yvc yvcVar) {
        this.b = zArr;
        this.c = rvcVar;
        this.d = yvcVar;
    }
}
