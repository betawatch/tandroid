// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cn5 implements Runnable {
    public final /* synthetic */ dn5 a;

    public cn5(dn5 dn5Var) {
        this.a = dn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null || !sharedInstance.isMicMute()) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) sharedInstance.groupCall.d.f(sharedInstance.getSelfId());
        if (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || hh2.w(14, sharedInstance.getChat())) {
            dn5 dn5Var = this.a;
            cn.h3(dn5Var.f, 90L);
            try {
                dn5Var.performHapticFeedback(3, 2);
            } catch (Exception unused) {
            }
            dn5Var.c = true;
        }
    }
}
