// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class ufb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xfb b;

    public /* synthetic */ ufb(xfb xfbVar, byte b) {
        this.a = b;
        this.b = xfbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xfb xfbVar = this.b;
        switch (b) {
            case 0:
                xfbVar.u = false;
                xfbVar.w = true;
                uv7.f(xfbVar.c).k(uv7.C5, xfbVar, Boolean.FALSE);
                break;
            case 1:
                xfbVar.z = false;
                break;
            case 2:
                xfbVar.k.clear();
                xfbVar.d(true);
                break;
            default:
                uv7.f(xfbVar.c).k(uv7.C5, xfbVar);
                break;
        }
    }
}
