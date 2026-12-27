// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ud5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfe b;
    public final /* synthetic */ Exception c;

    public /* synthetic */ ud5(xfe xfeVar, Exception exc, byte b) {
        this.a = b;
        this.b = xfeVar;
        this.c = exc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        xfe xfeVar = this.b;
        switch (b) {
            case 0:
                xfeVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 1:
                xfeVar.a(null, exc.getMessage() != null ? exc.getMessage() : "NULL_ERROR");
                break;
            case 2:
                xfeVar.a(null, exc.getMessage());
                break;
            default:
                xfeVar.a(null, exc.getMessage());
                break;
        }
    }
}
