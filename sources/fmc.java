// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class fmc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rvc b;
    public final /* synthetic */ String c;

    public /* synthetic */ fmc(rvc rvcVar, String str, byte b) {
        this.a = b;
        this.b = rvcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        rvc rvcVar = this.b;
        switch (b) {
            case 0:
                rvcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                rvcVar.a(null, str);
                break;
            case 2:
                rvcVar.a(null, str);
                break;
            default:
                rvcVar.a(null, str);
                break;
        }
    }
}
