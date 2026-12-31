// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class luf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ g8d c;
    public final /* synthetic */ long d;

    public /* synthetic */ luf(VoIPService voIPService, g8d g8dVar, long j, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = g8dVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        g8d g8dVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$41(g8dVar, j);
                break;
            default:
                voIPService.lambda$startConferenceGroupCall$49(g8dVar, j);
                break;
        }
    }
}
