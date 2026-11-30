// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class i8b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l8b b;

    public /* synthetic */ i8b(l8b l8bVar, byte b) {
        this.a = b;
        this.b = l8bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l8b l8bVar = this.b;
        switch (b) {
            case 0:
                l8bVar.u = false;
                l8bVar.w = true;
                ep7.f(l8bVar.c).k(ep7.A5, l8bVar, Boolean.FALSE);
                break;
            case 1:
                l8bVar.z = false;
                break;
            case 2:
                l8bVar.k.clear();
                l8bVar.d(true);
                break;
            default:
                ep7.f(l8bVar.c).k(ep7.A5, l8bVar);
                break;
        }
    }
}
