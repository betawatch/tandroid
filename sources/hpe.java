// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hpe implements n4 {
    public final /* synthetic */ jpe a;

    public hpe(jpe jpeVar) {
        this.a = jpeVar;
    }

    public final void a() {
        jpe jpeVar = this.a;
        if (jpeVar.s0 != 17) {
            if (jpeVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                jpeVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    jpeVar.i(new u6e(this, (byte) 29));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(jpeVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", jpeVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", jpeVar.X0);
        intent.putExtra("can_video_call", jpeVar.X0);
        intent.putExtra("account", jpeVar.a);
        try {
            jpeVar.b.startService(intent);
        } catch (Throwable th) {
            lk4.g(th, true);
        }
    }

    public final void b() {
        jpe jpeVar = this.a;
        if (jpeVar.s0 == 17) {
            jpeVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            jpeVar.x0.b();
        }
    }
}
