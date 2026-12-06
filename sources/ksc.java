// default package

import android.content.Intent;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ksc implements n4 {
    public final /* synthetic */ msc a;

    public ksc(msc mscVar) {
        this.a = mscVar;
    }

    public final void a() {
        msc mscVar = this.a;
        if (mscVar.p0 != 17) {
            if (mscVar.b.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                mscVar.b.requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 101);
                return;
            } else {
                if (VoIPService.getSharedState() != null) {
                    mscVar.i(new unc(this, (byte) 7));
                    return;
                }
                return;
            }
        }
        Intent intent = new Intent(mscVar.b, (Class<?>) VoIPService.class);
        intent.putExtra("user_id", mscVar.d.id);
        intent.putExtra("is_outgoing", true);
        intent.putExtra("start_incall_activity", false);
        intent.putExtra("video_call", mscVar.U0);
        intent.putExtra("can_video_call", mscVar.U0);
        intent.putExtra("account", mscVar.a);
        try {
            mscVar.b.startService(intent);
        } catch (Throwable th) {
            if4.g(th, true);
        }
    }

    public final void b() {
        msc mscVar = this.a;
        if (mscVar.p0 == 17) {
            mscVar.u0.b();
        } else if (VoIPService.getSharedState() != null) {
            VoIPService.getSharedState().declineIncomingCall();
        } else {
            mscVar.u0.b();
        }
    }
}
