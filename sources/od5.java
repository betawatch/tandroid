// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
