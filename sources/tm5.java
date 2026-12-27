// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tm5 implements Runnable {
    public final /* synthetic */ um5 a;

    public tm5(um5 um5Var) {
        this.a = um5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || yg2.w(14, sharedInstance.getChat())) {
            um5 um5Var = this.a;
            an.i3(um5Var.f, 90L);
            try {
                um5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            um5Var.c = true;
        }
    }
}
