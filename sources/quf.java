// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class quf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ bvb c;

    public /* synthetic */ quf(VoIPService voIPService, bvb bvbVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bvb bvbVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startScreenCapture$62(bvbVar);
                break;
            case 1:
                voIPService.lambda$startGroupCall$31(bvbVar);
                break;
            default:
                voIPService.lambda$startGroupCall$25(bvbVar);
                break;
        }
    }
}
