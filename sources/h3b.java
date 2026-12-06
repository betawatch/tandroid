// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class h3b implements mkc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ x4b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ mkc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ mkc f;

    public /* synthetic */ h3b(x4b x4bVar, int i, mkc mkcVar, boolean[] zArr, mkc mkcVar2) {
        this.b = x4bVar;
        this.c = i;
        this.d = mkcVar;
        this.e = zArr;
        this.f = mkcVar2;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        mkc mkcVar = this.f;
        boolean[] zArr = this.e;
        mkc mkcVar2 = this.d;
        int i = this.c;
        x4b x4bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    x4bVar.P();
                }
                if (mkcVar2 != null) {
                    mkcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (mkcVar != null) {
                    mkcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    x4bVar.P();
                }
                if (mkcVar2 != null) {
                    mkcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (mkcVar != null) {
                    mkcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h3b(x4b x4bVar, boolean[] zArr, int i, mkc mkcVar, mkc mkcVar2) {
        this.b = x4bVar;
        this.e = zArr;
        this.c = i;
        this.d = mkcVar;
        this.f = mkcVar2;
    }
}
