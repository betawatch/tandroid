// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class re5 implements Runnable {
    public final /* synthetic */ se5 a;

    public re5(se5 se5Var) {
        this.a = se5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ne2.w(14, sharedInstance.getChat())) {
            se5 se5Var = this.a;
            pl.f3(se5Var.f, 90L);
            try {
                se5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            se5Var.c = true;
        }
    }
}
