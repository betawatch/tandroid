// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class rfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ufb b;

    public /* synthetic */ rfb(ufb ufbVar, byte b) {
        this.a = b;
        this.b = ufbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                ufbVar.u = false;
                ufbVar.w = true;
                rv7.f(ufbVar.c).k(rv7.C5, ufbVar, Boolean.FALSE);
                break;
            case 1:
                ufbVar.z = false;
                break;
            case 2:
                ufbVar.k.clear();
                ufbVar.d(true);
                break;
            default:
                rv7.f(ufbVar.c).k(rv7.C5, ufbVar);
                break;
        }
    }
}
