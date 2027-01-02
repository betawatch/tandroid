// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class nuf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ bvb d;

    public /* synthetic */ nuf(bvb bvbVar, VoIPService voIPService, TLObject tLObject) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.c = tLObject;
        this.d = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        bvb bvbVar = this.d;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$acceptIncomingCall$98(bvbVar, tLObject);
                break;
            case 1:
                voIPService.lambda$startGroupCheckShortpoll$64(tLObject, bvbVar);
                break;
            default:
                voIPService.lambda$processAcceptedCall$22(bvbVar, tLObject);
                break;
        }
    }

    public /* synthetic */ nuf(VoIPService voIPService, bvb bvbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = voIPService;
        this.d = bvbVar;
        this.c = tLObject;
    }
}
