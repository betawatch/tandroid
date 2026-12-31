// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class quf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;

    public /* synthetic */ quf(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$7(tLObject, jxbVar);
                break;
            case 1:
                voIPService.lambda$declineIncomingCall$102(tLObject, jxbVar);
                break;
            case 2:
                voIPService.lambda$processAcceptedCall$23(tLObject, jxbVar);
                break;
            case 3:
                voIPService.lambda$acceptIncomingCall$99(tLObject, jxbVar);
                break;
            case 4:
                voIPService.lambda$startGroupCheckShortpoll$65(tLObject, jxbVar);
                break;
            case 5:
                voIPService.lambda$startGroupCall$26(tLObject, jxbVar);
                break;
            case 6:
                voIPService.lambda$stopScreenCapture$15(tLObject, jxbVar);
                break;
            case 7:
                voIPService.lambda$hangUp$4(tLObject, jxbVar);
                break;
            default:
                voIPService.lambda$hangUp$5(tLObject, jxbVar);
                break;
        }
    }
}
