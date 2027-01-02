// default package

import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ir2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ConferenceCall b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLObject d;
    public final /* synthetic */ bvb e;

    public /* synthetic */ ir2(ConferenceCall conferenceCall, long j, TLObject tLObject, bvb bvbVar, byte b) {
        this.a = b;
        this.b = conferenceCall;
        this.c = j;
        this.d = tLObject;
        this.e = bvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bvb bvbVar = this.e;
        TLObject tLObject = this.d;
        long j = this.c;
        ConferenceCall conferenceCall = this.b;
        switch (b) {
            case 0:
                conferenceCall.lambda$pull_outbound$5(j, tLObject, bvbVar);
                break;
            case 1:
                conferenceCall.lambda$updateParticipants$10(j, tLObject, bvbVar);
                break;
            default:
                conferenceCall.lambda$kick$12(j, tLObject, bvbVar);
                break;
        }
    }
}
