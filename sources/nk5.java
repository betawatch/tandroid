// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nk5 implements m28 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public nk5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vg2 vg2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            q28.e().n(this, q28.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (vg2Var = sharedInstance.groupCall) == null || (groupCall = vg2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            nl5.O0(this.b, this.c, null, null, false, null);
        }
    }
}
