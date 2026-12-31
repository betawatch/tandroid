// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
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
                ws7.f(l8bVar.c).k(ws7.G5, l8bVar, Boolean.FALSE);
                break;
            case 1:
                l8bVar.z = false;
                break;
            case 2:
                l8bVar.k.clear();
                l8bVar.d(true);
                break;
            default:
                ws7.f(l8bVar.c).k(ws7.G5, l8bVar);
                break;
        }
    }
}
