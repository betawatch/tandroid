// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nza implements ngc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e1b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ngc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ ngc f;

    public /* synthetic */ nza(e1b e1bVar, int i, ngc ngcVar, boolean[] zArr, ngc ngcVar2) {
        this.b = e1bVar;
        this.c = i;
        this.d = ngcVar;
        this.e = zArr;
        this.f = ngcVar2;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        ngc ngcVar = this.f;
        boolean[] zArr = this.e;
        ngc ngcVar2 = this.d;
        int i = this.c;
        e1b e1bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    e1bVar.P();
                }
                if (ngcVar2 != null) {
                    ngcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (ngcVar != null) {
                    ngcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    e1bVar.P();
                }
                if (ngcVar2 != null) {
                    ngcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (ngcVar != null) {
                    ngcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ nza(e1b e1bVar, boolean[] zArr, int i, ngc ngcVar, ngc ngcVar2) {
        this.b = e1bVar;
        this.e = zArr;
        this.c = i;
        this.d = ngcVar;
        this.f = ngcVar2;
    }
}
