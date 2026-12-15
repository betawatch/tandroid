// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ch5 implements Runnable {
    public final /* synthetic */ dh5 a;

    public ch5(dh5 dh5Var) {
        this.a = dh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) {
            dh5 dh5Var = this.a;
            bm.g3(dh5Var.f, 90L);
            try {
                dh5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            dh5Var.c = true;
        }
    }
}
