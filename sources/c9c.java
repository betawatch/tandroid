// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iic b;
    public final /* synthetic */ String c;

    public /* synthetic */ c9c(iic iicVar, String str, byte b) {
        this.a = b;
        this.b = iicVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                iicVar.a(str, Boolean.FALSE);
                break;
            case 1:
                iicVar.a(null, str);
                break;
            case 2:
                iicVar.a(null, str);
                break;
            default:
                iicVar.a(null, str);
                break;
        }
    }
}
