// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class lif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ d1c c;

    public /* synthetic */ lif(VoIPService voIPService, d1c d1cVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = d1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d1c d1cVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startGroupCall$29(d1cVar);
                break;
            default:
                voIPService.lambda$startConferenceGroupCall$40(d1cVar);
                break;
        }
    }
}
