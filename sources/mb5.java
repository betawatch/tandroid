// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class mb5 implements Runnable {
    public final /* synthetic */ nb5 a;

    public mb5(nb5 nb5Var) {
        this.a = nb5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || fd2.w(14, sharedInstance.getChat())) {
            nb5 nb5Var = this.a;
            gl.e3(nb5Var.f, 90L);
            try {
                nb5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            nb5Var.c = true;
        }
    }
}
