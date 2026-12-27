// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class cpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fpb b;

    public /* synthetic */ cpb(fpb fpbVar, byte b) {
        this.a = b;
        this.b = fpbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fpb fpbVar = this.b;
        switch (b) {
            case 0:
                fpbVar.u = false;
                fpbVar.w = true;
                e38.f(fpbVar.c).k(e38.G5, fpbVar, Boolean.FALSE);
                break;
            case 1:
                fpbVar.z = false;
                break;
            case 2:
                fpbVar.k.clear();
                fpbVar.d(true);
                break;
            default:
                e38.f(fpbVar.c).k(e38.G5, fpbVar);
                break;
        }
    }
}
