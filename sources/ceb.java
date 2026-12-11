// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ceb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ feb b;

    public /* synthetic */ ceb(feb febVar, byte b) {
        this.a = b;
        this.b = febVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        feb febVar = this.b;
        switch (b) {
            case 0:
                febVar.u = false;
                febVar.w = true;
                ru7.f(febVar.c).k(ru7.C5, febVar, Boolean.FALSE);
                break;
            case 1:
                febVar.z = false;
                break;
            case 2:
                febVar.k.clear();
                febVar.d(true);
                break;
            default:
                ru7.f(febVar.c).k(ru7.C5, febVar);
                break;
        }
    }
}
