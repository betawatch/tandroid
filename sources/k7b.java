// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class k7b implements cqc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ a9b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cqc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ cqc f;

    public /* synthetic */ k7b(a9b a9bVar, int i, cqc cqcVar, boolean[] zArr, cqc cqcVar2) {
        this.b = a9bVar;
        this.c = i;
        this.d = cqcVar;
        this.e = zArr;
        this.f = cqcVar2;
    }

    @Override // cqc
    public final void a(Object obj) {
        byte b = this.a;
        cqc cqcVar = this.f;
        boolean[] zArr = this.e;
        cqc cqcVar2 = this.d;
        int i = this.c;
        a9b a9bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    a9bVar.P();
                }
                if (cqcVar2 != null) {
                    cqcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (cqcVar != null) {
                    cqcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    a9bVar.P();
                }
                if (cqcVar2 != null) {
                    cqcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (cqcVar != null) {
                    cqcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k7b(a9b a9bVar, boolean[] zArr, int i, cqc cqcVar, cqc cqcVar2) {
        this.b = a9bVar;
        this.e = zArr;
        this.c = i;
        this.d = cqcVar;
        this.f = cqcVar2;
    }
}
