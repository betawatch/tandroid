// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c85 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ c85(qmc qmcVar, Exception exc, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                qmcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                qmcVar.a(null, exc.getMessage());
                break;
            default:
                qmcVar.a(null, exc.getMessage());
                break;
        }
    }
}
