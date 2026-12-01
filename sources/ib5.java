// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ib5 implements kr7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public ib5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yd2 yd2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            or7.e().n(this, or7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (yd2Var = sharedInstance.groupCall) == null || (groupCall = yd2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            jc5.N0(this.b, this.c, null, null, false, null);
        }
    }
}
