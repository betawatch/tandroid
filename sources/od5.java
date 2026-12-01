// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class od5 implements Runnable {
    public final /* synthetic */ pd5 a;

    public od5(pd5 pd5Var) {
        this.a = pd5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ae2.w(14, sharedInstance.getChat())) {
            pd5 pd5Var = this.a;
            gl.e3(pd5Var.f, 90L);
            try {
                pd5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            pd5Var.c = true;
        }
    }
}
