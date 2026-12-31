// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class suf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ jxb c;

    public /* synthetic */ suf(VoIPService voIPService, jxb jxbVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = jxbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jxb jxbVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startScreenCapture$62(jxbVar);
                break;
            case 1:
                voIPService.lambda$startGroupCall$31(jxbVar);
                break;
            default:
                voIPService.lambda$startGroupCall$25(jxbVar);
                break;
        }
    }
}
