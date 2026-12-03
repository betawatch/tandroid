// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
