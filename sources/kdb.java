// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kdb implements yvc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ afb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ yvc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ yvc f;

    public /* synthetic */ kdb(afb afbVar, int i, yvc yvcVar, boolean[] zArr, yvc yvcVar2) {
        this.b = afbVar;
        this.c = i;
        this.d = yvcVar;
        this.e = zArr;
        this.f = yvcVar2;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        yvc yvcVar = this.f;
        boolean[] zArr = this.e;
        yvc yvcVar2 = this.d;
        int i = this.c;
        afb afbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    afbVar.P();
                }
                if (yvcVar2 != null) {
                    yvcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (yvcVar != null) {
                    yvcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    afbVar.P();
                }
                if (yvcVar2 != null) {
                    yvcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (yvcVar != null) {
                    yvcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ kdb(afb afbVar, boolean[] zArr, int i, yvc yvcVar, yvc yvcVar2) {
        this.b = afbVar;
        this.e = zArr;
        this.c = i;
        this.d = yvcVar;
        this.f = yvcVar2;
    }
}
