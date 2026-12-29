// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class l5b implements nbf {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ nbf c;
    public final /* synthetic */ ubf d;

    public /* synthetic */ l5b(ubf ubfVar, boolean[] zArr, nbf nbfVar) {
        this.d = ubfVar;
        this.b = zArr;
        this.c = nbfVar;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ubf ubfVar = this.d;
        nbf nbfVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                nbfVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                nbfVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (ubfVar != null) {
                    ubfVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l5b(boolean[] zArr, nbf nbfVar, ubf ubfVar) {
        this.b = zArr;
        this.c = nbfVar;
        this.d = ubfVar;
    }
}
