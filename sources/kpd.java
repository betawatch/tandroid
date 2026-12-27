// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kpd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mpd b;
    public final /* synthetic */ lpd c;

    public /* synthetic */ kpd(mpd mpdVar, lpd lpdVar, byte b) {
        this.a = b;
        this.b = mpdVar;
        this.c = lpdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lpd lpdVar = this.c;
        mpd mpdVar = this.b;
        switch (b) {
            case 0:
                mpdVar.a(lpdVar);
                break;
            case 1:
                mpdVar.a(lpdVar);
                break;
            default:
                mpdVar.a(lpdVar);
                break;
        }
    }
}
