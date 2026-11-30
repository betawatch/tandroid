// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iza implements ggc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ggc c;
    public final /* synthetic */ ngc d;

    public /* synthetic */ iza(ngc ngcVar, boolean[] zArr, ggc ggcVar) {
        this.d = ngcVar;
        this.b = zArr;
        this.c = ggcVar;
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ngc ngcVar = this.d;
        ggc ggcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (ngcVar != null) {
                    ngcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                ggcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                ggcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (ngcVar != null) {
                    ngcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ iza(boolean[] zArr, ggc ggcVar, ngc ngcVar) {
        this.b = zArr;
        this.c = ggcVar;
        this.d = ngcVar;
    }
}
