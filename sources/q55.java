// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ iic b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ q55(iic iicVar, Exception exc, byte b) {
        this.a = b;
        this.b = iicVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        iic iicVar = this.b;
        switch (b) {
            case 0:
                iicVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                iicVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                iicVar.a(null, exc.getMessage());
                break;
            default:
                iicVar.a(null, exc.getMessage());
                break;
        }
    }
}
