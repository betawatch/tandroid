// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ldc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qmc b;
    public final /* synthetic */ String c;

    public /* synthetic */ ldc(qmc qmcVar, String str, byte b) {
        this.a = b;
        this.b = qmcVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        qmc qmcVar = this.b;
        switch (b) {
            case 0:
                qmcVar.a(str, Boolean.FALSE);
                break;
            case 1:
                qmcVar.a(null, str);
                break;
            case 2:
                qmcVar.a(null, str);
                break;
            default:
                qmcVar.a(null, str);
                break;
        }
    }
}
