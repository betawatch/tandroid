// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sfb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfb b;

    public /* synthetic */ sfb(vfb vfbVar, byte b) {
        this.a = b;
        this.b = vfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vfb vfbVar = this.b;
        switch (b) {
            case 0:
                vfbVar.u = false;
                vfbVar.w = true;
                sv7.f(vfbVar.c).k(sv7.C5, vfbVar, Boolean.FALSE);
                break;
            case 1:
                vfbVar.z = false;
                break;
            case 2:
                vfbVar.k.clear();
                vfbVar.d(true);
                break;
            default:
                sv7.f(vfbVar.c).k(sv7.C5, vfbVar);
                break;
        }
    }
}
