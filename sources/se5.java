// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class se5 implements kv7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public se5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // kv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ze2 ze2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            ov7.e().n(this, ov7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (ze2Var = sharedInstance.groupCall) == null || (groupCall = ze2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            sf5.N0(this.b, this.c, null, null, false, null);
        }
    }
}
