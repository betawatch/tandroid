// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class cc5 implements zr7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public cc5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        le2 le2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            ds7.e().n(this, ds7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (le2Var = sharedInstance.groupCall) == null || (groupCall = le2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            dd5.N0(this.b, this.c, null, null, false, null);
        }
    }
}
