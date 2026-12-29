// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class mfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pfb b;

    public /* synthetic */ mfb(pfb pfbVar, byte b) {
        this.a = b;
        this.b = pfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pfb pfbVar = this.b;
        switch (b) {
            case 0:
                pfbVar.u = false;
                pfbVar.w = true;
                ex7.f(pfbVar.c).k(ex7.G5, pfbVar, Boolean.FALSE);
                break;
            case 1:
                pfbVar.z = false;
                break;
            case 2:
                pfbVar.k.clear();
                pfbVar.d(true);
                break;
            default:
                ex7.f(pfbVar.c).k(ex7.G5, pfbVar);
                break;
        }
    }
}
