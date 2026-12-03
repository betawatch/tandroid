// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s55 implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iic b;

    public /* synthetic */ s55(iic iicVar, byte b) {
        this.a = b;
        this.b = iicVar;
    }

    @Override // iic
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                iicVar.a((l65) obj, (String) obj2);
                break;
            default:
                iicVar.a((Long) obj, (Boolean) obj2);
                break;
        }
    }
}
