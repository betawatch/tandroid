// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tpc implements n4 {
    public final /* synthetic */ vpc a;

    public tpc(vpc vpcVar) {
        this.a = vpcVar;
    }

    public final void a() {
        vpc vpcVar = this.a;
        if (vpcVar.p0 != 17) {
            if (vpcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                vpcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    vpcVar.i(new lpc(this, (byte) 3));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(vpcVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", vpcVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", vpcVar.U0);
        intent.putExtra("can_video_call", vpcVar.U0);
        intent.putExtra("account", vpcVar.a);
        try {
            vpcVar.b.startService(intent);
        } catch (Throwable th) {
            zd4.g(th, true);
        }
    }

    public final void b() {
        vpc vpcVar = this.a;
        if (vpcVar.p0 == 17) {
            vpcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            vpcVar.u0.b();
        }
    }
}
