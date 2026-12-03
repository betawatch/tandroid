// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class nqc implements n4 {
    public final /* synthetic */ pqc a;

    public nqc(pqc pqcVar) {
        this.a = pqcVar;
    }

    public final void a() {
        pqc pqcVar = this.a;
        byte b = 1;
        if (pqcVar.p0 != 17) {
            if (pqcVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                pqcVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    pqcVar.i(new hqc(this, b));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(pqcVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", pqcVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", pqcVar.U0);
        intent.putExtra("can_video_call", pqcVar.U0);
        intent.putExtra("account", pqcVar.a);
        try {
            pqcVar.b.startService(intent);
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    public final void b() {
        pqc pqcVar = this.a;
        if (pqcVar.p0 == 17) {
            pqcVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            pqcVar.u0.b();
        }
    }
}
