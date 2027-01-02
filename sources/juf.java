// default package

import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class juf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ VoIPService b;
    public final /* synthetic */ k8d c;
    public final /* synthetic */ long d;

    public /* synthetic */ juf(VoIPService voIPService, k8d k8dVar, long j, byte b) {
        this.a = b;
        this.b = voIPService;
        this.c = k8dVar;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        k8d k8dVar = this.c;
        VoIPService voIPService = this.b;
        switch (b) {
            case 0:
                voIPService.lambda$startConferenceGroupCall$41(k8dVar, j);
                break;
            default:
                voIPService.lambda$startConferenceGroupCall$49(k8dVar, j);
                break;
        }
    }
}
