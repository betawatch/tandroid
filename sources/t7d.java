// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class t7d implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ qs7 c;

    public /* synthetic */ t7d(VoIPService voIPService, qs7 qs7Var, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = qs7Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qs7 qs7Var = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startOutgoingCall$11(qs7Var, tLObject, tL_error);
                break;
            default:
                voIPService.lambda$acceptIncomingCall$100(qs7Var, tLObject, tL_error);
                break;
        }
    }
}
