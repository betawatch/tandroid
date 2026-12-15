// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o5b implements zmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e7b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ zmc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ zmc f;

    public /* synthetic */ o5b(e7b e7bVar, int i, zmc zmcVar, boolean[] zArr, zmc zmcVar2) {
        this.b = e7bVar;
        this.c = i;
        this.d = zmcVar;
        this.e = zArr;
        this.f = zmcVar2;
    }

    @Override // zmc
    public final void a(Object obj) {
        byte b = this.a;
        zmc zmcVar = this.f;
        boolean[] zArr = this.e;
        zmc zmcVar2 = this.d;
        int i = this.c;
        e7b e7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    e7bVar.P();
                }
                if (zmcVar2 != null) {
                    zmcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    e7bVar.P();
                }
                if (zmcVar2 != null) {
                    zmcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (zmcVar != null) {
                    zmcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o5b(e7b e7bVar, boolean[] zArr, int i, zmc zmcVar, zmc zmcVar2) {
        this.b = e7bVar;
        this.e = zArr;
        this.c = i;
        this.d = zmcVar;
        this.f = zmcVar2;
    }
}
