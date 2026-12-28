// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class oda implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vfa b;
    public final /* synthetic */ dwc c;

    public /* synthetic */ oda(vfa vfaVar, dwc dwcVar, byte b) {
        this.a = b;
        this.b = vfaVar;
        this.c = dwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dwc dwcVar = this.c;
        vfa vfaVar = this.b;
        switch (b) {
            case 0:
                vfaVar.getMessagesController().c4(dwcVar.pts, dwcVar.pts_count, dwcVar.message.peer_id.channel_id);
                break;
            default:
                vfaVar.getMessagesController().c4(dwcVar.pts, dwcVar.pts_count, dwcVar.message.peer_id.channel_id);
                break;
        }
    }
}
