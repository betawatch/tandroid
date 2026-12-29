// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hmf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ u3c c;

    public /* synthetic */ hmf(VoIPService voIPService, u3c u3cVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = u3cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u3c u3cVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startGroupCall$29(u3cVar);
                break;
            default:
                voIPService.lambda$startConferenceGroupCall$40(u3cVar);
                break;
        }
    }
}
