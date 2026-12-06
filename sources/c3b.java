// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class c3b implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ fkc c;
    public final /* synthetic */ mkc d;

    public /* synthetic */ c3b(mkc mkcVar, boolean[] zArr, fkc fkcVar) {
        this.d = mkcVar;
        this.b = zArr;
        this.c = fkcVar;
    }

    @Override // fkc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        mkc mkcVar = this.d;
        fkc fkcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (mkcVar != null) {
                    mkcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                fkcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                fkcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (mkcVar != null) {
                    mkcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c3b(boolean[] zArr, fkc fkcVar, mkc mkcVar) {
        this.b = zArr;
        this.c = fkcVar;
        this.d = mkcVar;
    }
}
