// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ue5 implements nv7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public ue5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            rv7.e().n(this, rv7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (ze2Var = sharedInstance.groupCall) == null || (groupCall = ze2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            uf5.N0(this.b, this.c, null, null, false, null);
        }
    }
}
