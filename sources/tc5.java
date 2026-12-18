// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvc b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ tc5(rvc rvcVar, Exception exc, byte b) {
        this.a = b;
        this.b = rvcVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                rvcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                rvcVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                rvcVar.a(null, exc.getMessage());
                break;
            default:
                rvcVar.a(null, exc.getMessage());
                break;
        }
    }
}
