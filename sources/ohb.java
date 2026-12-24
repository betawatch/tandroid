// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ohb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rhb b;

    public /* synthetic */ ohb(rhb rhbVar, byte b) {
        this.a = b;
        this.b = rhbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rhb rhbVar = this.b;
        switch (b) {
            case 0:
                rhbVar.u = false;
                rhbVar.w = true;
                xw7.f(rhbVar.c).k(xw7.F5, rhbVar, Boolean.FALSE);
                break;
            case 1:
                rhbVar.z = false;
                break;
            case 2:
                rhbVar.k.clear();
                rhbVar.d(true);
                break;
            default:
                xw7.f(rhbVar.c).k(xw7.F5, rhbVar);
                break;
        }
    }
}
