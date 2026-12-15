// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k5b implements qmc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ a7b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qmc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ qmc f;

    public /* synthetic */ k5b(a7b a7bVar, int i, qmc qmcVar, boolean[] zArr, qmc qmcVar2) {
        this.b = a7bVar;
        this.c = i;
        this.d = qmcVar;
        this.e = zArr;
        this.f = qmcVar2;
    }

    @Override // qmc
    public final void a(Object obj) {
        byte b = this.a;
        qmc qmcVar = this.f;
        boolean[] zArr = this.e;
        qmc qmcVar2 = this.d;
        int i = this.c;
        a7b a7bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    a7bVar.P();
                }
                if (qmcVar2 != null) {
                    qmcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (qmcVar != null) {
                    qmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    a7bVar.P();
                }
                if (qmcVar2 != null) {
                    qmcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (qmcVar != null) {
                    qmcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k5b(a7b a7bVar, boolean[] zArr, int i, qmc qmcVar, qmc qmcVar2) {
        this.b = a7bVar;
        this.e = zArr;
        this.c = i;
        this.d = qmcVar;
        this.f = qmcVar2;
    }
}
