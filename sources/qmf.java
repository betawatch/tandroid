// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qmf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ y1d c;
    public final /* synthetic */ long d;

    public /* synthetic */ qmf(VoIPService voIPService, y1d y1dVar, long j, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = y1dVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        y1d y1dVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$49(y1dVar, j);
                break;
            default:
                voIPService.lambda$startConferenceGroupCall$41(y1dVar, j);
                break;
        }
    }
}
