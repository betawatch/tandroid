// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class je5 implements Runnable {
    public final /* synthetic */ ke5 a;

    public je5(ke5 ke5Var) {
        this.a = ke5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ne2.w(14, sharedInstance.getChat())) {
            ke5 ke5Var = this.a;
            ol.e3(ke5Var.f, 90L);
            try {
                ke5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            ke5Var.c = true;
        }
    }
}
