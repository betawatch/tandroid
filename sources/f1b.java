// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f1b implements iic {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ iic c;
    public final /* synthetic */ pic d;

    public /* synthetic */ f1b(pic picVar, boolean[] zArr, iic iicVar) {
        this.d = picVar;
        this.b = zArr;
        this.c = iicVar;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        pic picVar = this.d;
        iic iicVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (picVar != null) {
                    picVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                iicVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                iicVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (picVar != null) {
                    picVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ f1b(boolean[] zArr, iic iicVar, pic picVar) {
        this.b = zArr;
        this.c = iicVar;
        this.d = picVar;
    }
}
