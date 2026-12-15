// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ah5 implements Runnable {
    public final /* synthetic */ bh5 a;

    public ah5(bh5 bh5Var) {
        this.a = bh5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || bf2.w(14, sharedInstance.getChat())) {
            bh5 bh5Var = this.a;
            bm.g3(bh5Var.f, 90L);
            try {
                bh5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            bh5Var.c = true;
        }
    }
}
