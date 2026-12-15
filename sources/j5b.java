// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j5b implements smc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ smc c;
    public final /* synthetic */ zmc d;

    public /* synthetic */ j5b(zmc zmcVar, boolean[] zArr, smc smcVar) {
        this.d = zmcVar;
        this.b = zArr;
        this.c = smcVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zmc zmcVar = this.d;
        smc smcVar = this.c;
        boolean[] zArr = this.b;
        Long l = (Long) obj;
        Boolean bool = (Boolean) obj2;
        switch (b) {
            case 0:
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                }
                zArr[0] = true;
                smcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                break;
            default:
                zArr[0] = true;
                smcVar.a(bool.booleanValue() ? "paid" : "failed", l);
                if (zmcVar != null) {
                    zmcVar.a(Boolean.TRUE);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ j5b(boolean[] zArr, smc smcVar, zmc zmcVar) {
        this.b = zArr;
        this.c = smcVar;
        this.d = zmcVar;
    }
}
