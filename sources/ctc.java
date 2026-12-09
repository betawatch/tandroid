// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ctc implements n4 {
    public final /* synthetic */ etc a;

    public ctc(etc etcVar) {
        this.a = etcVar;
    }

    public final void a() {
        etc etcVar = this.a;
        if (etcVar.p0 != 17) {
            if (etcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                etcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    etcVar.i(new inc(this, (byte) 13));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(etcVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", etcVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", etcVar.U0);
        intent.putExtra("can_video_call", etcVar.U0);
        intent.putExtra("account", etcVar.a);
        try {
            etcVar.b.startService(intent);
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    public final void b() {
        etc etcVar = this.a;
        if (etcVar.p0 == 17) {
            etcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            etcVar.u0.b();
        }
    }
}
