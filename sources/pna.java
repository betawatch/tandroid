// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class pna implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wpa b;
    public final /* synthetic */ bdc c;

    public /* synthetic */ pna(wpa wpaVar, bdc bdcVar, byte b) {
        this.a = b;
        this.b = wpaVar;
        this.c = bdcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bdc bdcVar = this.c;
        wpa wpaVar = this.b;
        switch (b) {
            case 0:
                wpaVar.getMessagesController().c4(bdcVar.pts, bdcVar.pts_count, bdcVar.message.peer_id.channel_id);
                break;
            default:
                wpaVar.getMessagesController().c4(bdcVar.pts, bdcVar.pts_count, bdcVar.message.peer_id.channel_id);
                break;
        }
    }
}
