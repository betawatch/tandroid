// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class b4b implements d8f {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ o5b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ d8f d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ d8f f;

    public /* synthetic */ b4b(o5b o5bVar, int i, d8f d8fVar, boolean[] zArr, d8f d8fVar2) {
        this.b = o5bVar;
        this.c = i;
        this.d = d8fVar;
        this.e = zArr;
        this.f = d8fVar2;
    }

    @Override // d8f
    public final void a(Object obj) {
        byte b = this.a;
        d8f d8fVar = this.f;
        boolean[] zArr = this.e;
        d8f d8fVar2 = this.d;
        int i = this.c;
        o5b o5bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    o5bVar.P();
                }
                if (d8fVar2 != null) {
                    d8fVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (d8fVar != null) {
                    d8fVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    o5bVar.P();
                }
                if (d8fVar2 != null) {
                    d8fVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (d8fVar != null) {
                    d8fVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ b4b(o5b o5bVar, boolean[] zArr, int i, d8f d8fVar, d8f d8fVar2) {
        this.b = o5bVar;
        this.e = zArr;
        this.c = i;
        this.d = d8fVar;
        this.f = d8fVar2;
    }
}
