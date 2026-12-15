// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ d85(smc smcVar, Exception exc, byte b) {
        this.a = b;
        this.b = smcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        smc smcVar = this.b;
        switch (b) {
            case 0:
                smcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                smcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                smcVar.a(null, exc.getMessage());
                break;
            default:
                smcVar.a(null, exc.getMessage());
                break;
        }
    }
}
