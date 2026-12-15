// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uuc implements n4 {
    public final /* synthetic */ wuc a;

    public uuc(wuc wucVar) {
        this.a = wucVar;
    }

    public final void a() {
        wuc wucVar = this.a;
        if (wucVar.p0 != 17) {
            if (wucVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                wucVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    wucVar.i(new roc(this, (byte) 14));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(wucVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", wucVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", wucVar.U0);
        intent.putExtra("can_video_call", wucVar.U0);
        intent.putExtra("account", wucVar.a);
        try {
            wucVar.b.startService(intent);
        } catch (Throwable th) {
            bg4.g(th, true);
        }
    }

    public final void b() {
        wuc wucVar = this.a;
        if (wucVar.p0 == 17) {
            wucVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            wucVar.u0.b();
        }
    }
}
