// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class oqc implements n4 {
    public final /* synthetic */ qqc a;

    public oqc(qqc qqcVar) {
        this.a = qqcVar;
    }

    public final void a() {
        qqc qqcVar = this.a;
        if (qqcVar.p0 != 17) {
            if (qqcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                qqcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    qqcVar.i(new hqc(this, (byte) 2));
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
