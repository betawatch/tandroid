// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bfb implements qhe {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ sgb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ qhe d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ qhe f;

    public /* synthetic */ bfb(sgb sgbVar, int i, qhe qheVar, boolean[] zArr, qhe qheVar2) {
        this.b = sgbVar;
        this.c = i;
        this.d = qheVar;
        this.e = zArr;
        this.f = qheVar2;
    }

    @Override // qhe
    public final void a(Object obj) {
        byte b = this.a;
        qhe qheVar = this.f;
        boolean[] zArr = this.e;
        qhe qheVar2 = this.d;
        int i = this.c;
        sgb sgbVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    sgbVar.P();
                }
                if (qheVar2 != null) {
                    qheVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (qheVar != null) {
                    qheVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    sgbVar.P();
                }
                if (qheVar2 != null) {
                    qheVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (qheVar != null) {
                    qheVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ bfb(sgb sgbVar, boolean[] zArr, int i, qhe qheVar, qhe qheVar2) {
        this.b = sgbVar;
        this.e = zArr;
        this.c = i;
        this.d = qheVar;
        this.f = qheVar2;
    }
}
