// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class p7d implements n4 {
    public final /* synthetic */ r7d a;

    public p7d(r7d r7dVar) {
        this.a = r7dVar;
    }

    public final void a() {
        r7d r7dVar = this.a;
        if (r7dVar.s0 != 17) {
            if (r7dVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                r7dVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    r7dVar.i(new bpc(this, (byte) 28));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(r7dVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", r7dVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", r7dVar.X0);
        intent.putExtra("can_video_call", r7dVar.X0);
        intent.putExtra("account", r7dVar.a);
        try {
            r7dVar.b.startService(intent);
        } catch (Throwable th) {
            tk4.g(th, true);
        }
    }

    public final void b() {
        r7d r7dVar = this.a;
        if (r7dVar.s0 == 17) {
            r7dVar.x0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            r7dVar.x0.b();
        }
    }
}
