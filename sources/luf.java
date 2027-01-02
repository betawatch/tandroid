// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class luf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ pwb c;

    public /* synthetic */ luf(VoIPService voIPService, pwb pwbVar, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = pwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pwb pwbVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$40(pwbVar);
                break;
            default:
                voIPService.lambda$startGroupCall$29(pwbVar);
                break;
        }
    }
}
