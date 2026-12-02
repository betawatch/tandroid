// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oqc implements n4 {
    public final /* synthetic */ qqc a;

    public oqc(qqc qqcVar) {
        this.a = qqcVar;
    }

    public final void a() {
        qqc qqcVar = this.a;
        byte b = 1;
        if (qqcVar.p0 != 17) {
            if (qqcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                qqcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    qqcVar.i(new iqc(this, b));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(qqcVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", qqcVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", qqcVar.U0);
        intent.putExtra("can_video_call", qqcVar.U0);
        intent.putExtra("account", qqcVar.a);
        try {
            qqcVar.b.startService(intent);
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    public final void b() {
        qqc qqcVar = this.a;
        if (qqcVar.p0 == 17) {
            qqcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            qqcVar.u0.b();
        }
    }
}
