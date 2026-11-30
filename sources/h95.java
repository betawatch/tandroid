// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class h95 implements ap7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public h95(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // ap7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        dd2 dd2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            ep7.e().n(this, ep7.v2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (dd2Var = sharedInstance.groupCall) == null || (groupCall = dd2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            ha5.T0(this.b, this.c, null, null, false, null);
        }
    }
}
