// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f6d implements n4 {
    public final /* synthetic */ h6d a;

    public f6d(h6d h6dVar) {
        this.a = h6dVar;
    }

    public final void a() {
        h6d h6dVar = this.a;
        byte b = 1;
        if (h6dVar.s0 != 17) {
            if (h6dVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                h6dVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    h6dVar.i(new z5d(this, b));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(h6dVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", h6dVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", h6dVar.X0);
        intent.putExtra("can_video_call", h6dVar.X0);
        intent.putExtra("account", h6dVar.a);
        try {
            h6dVar.b.startService(intent);
        } catch (Throwable th) {
            rk4.g(th, true);
        }
    }

    public final void b() {
        h6d h6dVar = this.a;
        if (h6dVar.s0 == 17) {
            h6dVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            h6dVar.x0.b();
        }
    }
}
