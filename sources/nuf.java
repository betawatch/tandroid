// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class nuf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ xyb c;

    public /* synthetic */ nuf(VoIPService voIPService, xyb xybVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = xybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xyb xybVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$40(xybVar);
                break;
            default:
                voIPService.lambda$startGroupCall$29(xybVar);
                break;
        }
    }
}
