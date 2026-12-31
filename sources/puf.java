// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class puf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ jxb d;

    public /* synthetic */ puf(jxb jxbVar, VoIPService voIPService, TLObject tLObject) {
        this.a = (byte) 1;
        this.b = voIPService;
        this.c = tLObject;
        this.d = jxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        jxb jxbVar = this.d;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$acceptIncomingCall$98(jxbVar, tLObject);
                break;
            case 1:
                voIPService.lambda$startGroupCheckShortpoll$64(tLObject, jxbVar);
                break;
            default:
                voIPService.lambda$processAcceptedCall$22(jxbVar, tLObject);
                break;
        }
    }

    public /* synthetic */ puf(VoIPService voIPService, jxb jxbVar, TLObject tLObject, byte b) {
        this.a = b;
        this.b = voIPService;
        this.d = jxbVar;
        this.c = tLObject;
    }
}
