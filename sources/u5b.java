// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class u5b implements ubf {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ h7b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ubf d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ ubf f;

    public /* synthetic */ u5b(h7b h7bVar, int i, ubf ubfVar, boolean[] zArr, ubf ubfVar2) {
        this.b = h7bVar;
        this.c = i;
        this.d = ubfVar;
        this.e = zArr;
        this.f = ubfVar2;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        ubf ubfVar = this.f;
        boolean[] zArr = this.e;
        ubf ubfVar2 = this.d;
        int i = this.c;
        h7b h7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    h7bVar.P();
                }
                if (ubfVar2 != null) {
                    ubfVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    h7bVar.P();
                }
                if (ubfVar2 != null) {
                    ubfVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (ubfVar != null) {
                    ubfVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ u5b(h7b h7bVar, boolean[] zArr, int i, ubf ubfVar, ubf ubfVar2) {
        this.b = h7bVar;
        this.e = zArr;
        this.c = i;
        this.d = ubfVar;
        this.f = ubfVar2;
    }
}
