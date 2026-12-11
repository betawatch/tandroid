// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cg5 implements Runnable {
    public final /* synthetic */ dg5 a;

    public cg5(dg5 dg5Var) {
        this.a = dg5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || ve2.w(14, sharedInstance.getChat())) {
            dg5 dg5Var = this.a;
            am.g3(dg5Var.f, 90L);
            try {
                dg5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            dg5Var.c = true;
        }
    }
}
