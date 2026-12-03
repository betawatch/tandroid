// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k1b implements pic {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ b3b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ pic d;
    public final /* synthetic */ boolean[] e;
    public final /* synthetic */ pic f;

    public /* synthetic */ k1b(b3b b3bVar, int i, pic picVar, boolean[] zArr, pic picVar2) {
        this.b = b3bVar;
        this.c = i;
        this.d = picVar;
        this.e = zArr;
        this.f = picVar2;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        pic picVar = this.f;
        boolean[] zArr = this.e;
        pic picVar2 = this.d;
        int i = this.c;
        b3b b3bVar = this.b;
        Boolean bool = (Boolean) obj;
        switch (b) {
            case 0:
                zArr[0] = true;
                if (i > 0) {
                    b3bVar.P();
                }
                if (picVar2 != null) {
                    picVar2.a(bool.booleanValue() ? "paid" : "failed");
                }
                if (picVar != null) {
                    picVar.a(Boolean.TRUE);
                    break;
                }
                break;
            default:
                if (i > 0) {
                    b3bVar.P();
                }
                if (picVar2 != null) {
                    picVar2.a(Boolean.TRUE);
                }
                zArr[0] = true;
                if (picVar != null) {
                    picVar.a(bool.booleanValue() ? "paid" : "failed");
                    break;
                }
                break;
        }
    }

    public /* synthetic */ k1b(b3b b3bVar, boolean[] zArr, int i, pic picVar, pic picVar2) {
        this.b = b3bVar;
        this.e = zArr;
        this.c = i;
        this.d = picVar;
        this.f = picVar2;
    }
}
