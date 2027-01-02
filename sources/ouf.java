// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ouf implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;

    public /* synthetic */ ouf(VoIPService voIPService, byte b) {
        this.a = b;
        this.b = voIPService;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, bvb bvbVar) {
        byte b = this.a;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$7(tLObject, bvbVar);
                break;
            case 1:
                voIPService.lambda$declineIncomingCall$102(tLObject, bvbVar);
                break;
            case 2:
                voIPService.lambda$processAcceptedCall$23(tLObject, bvbVar);
                break;
            case 3:
                voIPService.lambda$acceptIncomingCall$99(tLObject, bvbVar);
                break;
            case 4:
                voIPService.lambda$startGroupCheckShortpoll$65(tLObject, bvbVar);
                break;
            case 5:
                voIPService.lambda$startGroupCall$26(tLObject, bvbVar);
                break;
            case 6:
                voIPService.lambda$stopScreenCapture$15(tLObject, bvbVar);
                break;
            case 7:
                voIPService.lambda$hangUp$4(tLObject, bvbVar);
                break;
            default:
                voIPService.lambda$hangUp$5(tLObject, bvbVar);
                break;
        }
    }
}
