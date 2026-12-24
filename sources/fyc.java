// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class fyc implements n4 {
    public final /* synthetic */ hyc a;

    public fyc(hyc hycVar) {
        this.a = hycVar;
    }

    public final void a() {
        hyc hycVar = this.a;
        if (hycVar.p0 != 17) {
            if (hycVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                hycVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    hycVar.i(new hsc(this, (byte) 14));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(hycVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", hycVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", hycVar.U0);
        intent.putExtra("can_video_call", hycVar.U0);
        intent.putExtra("account", hycVar.a);
        try {
            hycVar.b.startService(intent);
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    public final void b() {
        hyc hycVar = this.a;
        if (hycVar.p0 == 17) {
            hycVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            hycVar.u0.b();
        }
    }
}
