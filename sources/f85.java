// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f85 implements smc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smc b;

    public /* synthetic */ f85(smc smcVar, byte b) {
        this.a = b;
        this.b = smcVar;
    }

    @Override // smc
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                smcVar.a((z85) obj, (String) obj2);
                break;
            default:
                smcVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
