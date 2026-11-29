// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class jc5 implements Runnable {
    public final /* synthetic */ kc5 a;

    public jc5(kc5 kc5Var) {
        this.a = kc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || de2.w(14, sharedInstance.getChat())) {
            kc5 kc5Var = this.a;
            hm.d3(kc5Var.f, 90L);
            try {
                kc5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            kc5Var.c = true;
        }
    }
}
