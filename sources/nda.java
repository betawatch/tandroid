// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class nda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ gwc c;

    public /* synthetic */ nda(vfa vfaVar, gwc gwcVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = gwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gwc gwcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().d4(gwcVar.pts, -1, gwcVar.pts_count);
                break;
            case 1:
                vfaVar.getMessagesController().d4(gwcVar.pts, -1, gwcVar.pts_count);
                break;
            default:
                vfaVar.getMessagesController().d4(gwcVar.pts, -1, gwcVar.pts_count);
                break;
        }
    }
}
