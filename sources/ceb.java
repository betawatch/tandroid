// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ceb implements ege {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ tfb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ege d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ ege f;

    public /* synthetic */ ceb(tfb tfbVar, int i, ege egeVar, boolean[] zArr, ege egeVar2) {
        this.b = tfbVar;
        this.c = i;
        this.d = egeVar;
        this.e = zArr;
        this.f = egeVar2;
    }

    @Override // ege
    public final void a(Object obj) {
        byte b = this.a;
        ege egeVar = this.f;
        boolean[] zArr = this.e;
        ege egeVar2 = this.d;
        int i = this.c;
        tfb tfbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    tfbVar.P();
                }
                if (egeVar2 != null) {
                    egeVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (egeVar != null) {
                    egeVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    tfbVar.P();
                }
                if (egeVar2 != null) {
                    egeVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (egeVar != null) {
                    egeVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ ceb(tfb tfbVar, boolean[] zArr, int i, ege egeVar, ege egeVar2) {
        this.b = tfbVar;
        this.e = zArr;
        this.c = i;
        this.d = egeVar;
        this.f = egeVar2;
    }
}
