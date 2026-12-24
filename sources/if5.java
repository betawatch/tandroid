// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class if5 implements tw7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public if5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            xw7.e().n(this, xw7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (ze2Var = sharedInstance.groupCall) == null || (groupCall = ze2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            jg5.O0(this.b, this.c, null, null, false, null);
        }
    }
}
