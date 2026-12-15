// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q5b implements cnc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ g7b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cnc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ cnc f;

    public /* synthetic */ q5b(g7b g7bVar, int i, cnc cncVar, boolean[] zArr, cnc cncVar2) {
        this.b = g7bVar;
        this.c = i;
        this.d = cncVar;
        this.e = zArr;
        this.f = cncVar2;
    }

    @Override // cnc
    public final void a(Object obj) {
        byte b = this.a;
        cnc cncVar = this.f;
        boolean[] zArr = this.e;
        cnc cncVar2 = this.d;
        int i = this.c;
        g7b g7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    g7bVar.P();
                }
                if (cncVar2 != null) {
                    cncVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (cncVar != null) {
                    cncVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    g7bVar.P();
                }
                if (cncVar2 != null) {
                    cncVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (cncVar != null) {
                    cncVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ q5b(g7b g7bVar, boolean[] zArr, int i, cnc cncVar, cnc cncVar2) {
        this.b = g7bVar;
        this.e = zArr;
        this.c = i;
        this.d = cncVar;
        this.f = cncVar2;
    }
}
