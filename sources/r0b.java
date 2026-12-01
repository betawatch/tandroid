// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r0b implements shc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ i2b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ shc d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ shc f;

    public /* synthetic */ r0b(i2b i2bVar, int i, shc shcVar, boolean[] zArr, shc shcVar2) {
        this.b = i2bVar;
        this.c = i;
        this.d = shcVar;
        this.e = zArr;
        this.f = shcVar2;
    }

    @Override // shc
    public final void a(Object obj) {
        byte b = this.a;
        shc shcVar = this.f;
        boolean[] zArr = this.e;
        shc shcVar2 = this.d;
        int i = this.c;
        i2b i2bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    i2bVar.P();
                }
                if (shcVar2 != null) {
                    shcVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (shcVar != null) {
                    shcVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    i2bVar.P();
                }
                if (shcVar2 != null) {
                    shcVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (shcVar != null) {
                    shcVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ r0b(i2b i2bVar, boolean[] zArr, int i, shc shcVar, shc shcVar2) {
        this.b = i2bVar;
        this.e = zArr;
        this.c = i;
        this.d = shcVar;
        this.f = shcVar2;
    }
}
