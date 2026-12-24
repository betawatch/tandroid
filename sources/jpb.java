// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mpb b;

    public /* synthetic */ jpb(mpb mpbVar, byte b) {
        this.a = b;
        this.b = mpbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mpb mpbVar = this.b;
        switch (b) {
            case 0:
                mpbVar.u = false;
                mpbVar.w = true;
                j38.f(mpbVar.c).k(j38.G5, mpbVar, Boolean.FALSE);
                break;
            case 1:
                mpbVar.z = false;
                break;
            case 2:
                mpbVar.k.clear();
                mpbVar.d(true);
                break;
            default:
                j38.f(mpbVar.c).k(j38.G5, mpbVar);
                break;
        }
    }
}
