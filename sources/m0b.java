// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m0b implements lhc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ lhc c;
    public final /* synthetic */ shc d;

    public /* synthetic */ m0b(shc shcVar, boolean[] zArr, lhc lhcVar) {
        this.d = shcVar;
        this.b = zArr;
        this.c = lhcVar;
    }

    @Override // lhc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        shc shcVar = this.d;
        lhc lhcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (shcVar != null) {
                    shcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                lhcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                lhcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (shcVar != null) {
                    shcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ m0b(boolean[] zArr, lhc lhcVar, shc shcVar) {
        this.b = zArr;
        this.c = lhcVar;
        this.d = shcVar;
    }
}
