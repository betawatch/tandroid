// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g1b implements jic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ jic c;
    public final /* synthetic */ qic d;

    public /* synthetic */ g1b(qic qicVar, boolean[] zArr, jic jicVar) {
        this.d = qicVar;
        this.b = zArr;
        this.c = jicVar;
    }

    @Override // jic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        qic qicVar = this.d;
        jic jicVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (qicVar != null) {
                    qicVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                jicVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                jicVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (qicVar != null) {
                    qicVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ g1b(boolean[] zArr, jic jicVar, qic qicVar) {
        this.b = zArr;
        this.c = jicVar;
        this.d = qicVar;
    }
}
