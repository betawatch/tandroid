// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class qc5 implements Runnable {
    public final /* synthetic */ rc5 a;

    public qc5(rc5 rc5Var) {
        this.a = rc5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || gd2.w(14, sharedInstance.getChat())) {
            rc5 rc5Var = this.a;
            hl.e3(rc5Var.f, 90L);
            try {
                rc5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            rc5Var.c = true;
        }
    }
}
