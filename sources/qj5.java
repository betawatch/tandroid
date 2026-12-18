// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qj5 implements r18 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public qj5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bg2 bg2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            v18.e().n(this, v18.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (bg2Var = sharedInstance.groupCall) == null || (groupCall = bg2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            rk5.N0(this.b, this.c, null, null, false, null);
        }
    }
}
