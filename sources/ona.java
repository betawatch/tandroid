// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class ona implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ edc c;

    public /* synthetic */ ona(wpa wpaVar, edc edcVar, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = edcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        edc edcVar = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().d4(edcVar.pts, -1, edcVar.pts_count);
                break;
            case 1:
                wpaVar.getMessagesController().d4(edcVar.pts, -1, edcVar.pts_count);
                break;
            default:
                wpaVar.getMessagesController().d4(edcVar.pts, -1, edcVar.pts_count);
                break;
        }
    }
}
