// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class uif implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ ezc c;
    public final /* synthetic */ long d;

    public /* synthetic */ uif(VoIPService voIPService, ezc ezcVar, long j, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = ezcVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        ezc ezcVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$49(ezcVar, j);
                break;
            default:
                voIPService.lambda$startConferenceGroupCall$41(ezcVar, j);
                break;
        }
    }
}
