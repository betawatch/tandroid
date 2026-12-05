// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class csc implements n4 {
    public final /* synthetic */ esc a;

    public csc(esc escVar) {
        this.a = escVar;
    }

    public final void a() {
        esc escVar = this.a;
        if (escVar.p0 != 17) {
            if (escVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                escVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    escVar.i(new nnc(this, (byte) 7));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(escVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", escVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", escVar.U0);
        intent.putExtra("can_video_call", escVar.U0);
        intent.putExtra("account", escVar.a);
        try {
            escVar.b.startService(intent);
        } catch (Throwable th) {
            ef4.g(th, true);
        }
    }

    public final void b() {
        esc escVar = this.a;
        if (escVar.p0 == 17) {
            escVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            escVar.u0.b();
        }
    }
}
