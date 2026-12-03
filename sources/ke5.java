// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ke5 implements Runnable {
    public final /* synthetic */ le5 a;

    public ke5(le5 le5Var) {
        this.a = le5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || oe2.w(14, sharedInstance.getChat())) {
            le5 le5Var = this.a;
            pl.f3(le5Var.f, 90L);
            try {
                le5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            le5Var.c = true;
        }
    }
}
