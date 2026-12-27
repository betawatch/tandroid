// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rm5 implements Runnable {
    public final /* synthetic */ sm5 a;

    public rm5(sm5 sm5Var) {
        this.a = sm5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || xg2.w(14, sharedInstance.getChat())) {
            sm5 sm5Var = this.a;
            an.i3(sm5Var.f, 90L);
            try {
                sm5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            sm5Var.c = true;
        }
    }
}
