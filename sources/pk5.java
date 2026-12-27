// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pk5 implements a38 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public pk5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wg2 wg2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            e38.e().n(this, e38.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (wg2Var = sharedInstance.groupCall) == null || (groupCall = wg2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            pl5.O0(this.b, this.c, null, null, false, null);
        }
    }
}
