// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l1b implements qic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qic d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ qic f;

    public /* synthetic */ l1b(c3b c3bVar, int i, qic qicVar, boolean[] zArr, qic qicVar2) {
        this.b = c3bVar;
        this.c = i;
        this.d = qicVar;
        this.e = zArr;
        this.f = qicVar2;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        qic qicVar = this.f;
        boolean[] zArr = this.e;
        qic qicVar2 = this.d;
        int i = this.c;
        c3b c3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    c3bVar.P();
                }
                if (qicVar2 != null) {
                    qicVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (qicVar != null) {
                    qicVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    c3bVar.P();
                }
                if (qicVar2 != null) {
                    qicVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (qicVar != null) {
                    qicVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l1b(c3b c3bVar, boolean[] zArr, int i, qic qicVar, qic qicVar2) {
        this.b = c3bVar;
        this.e = zArr;
        this.c = i;
        this.d = qicVar;
        this.f = qicVar2;
    }
}
