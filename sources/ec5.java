// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class ec5 implements as7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public ec5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        me2 me2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            es7.e().n(this, es7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (me2Var = sharedInstance.groupCall) == null || (groupCall = me2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            fd5.N0(this.b, this.c, null, null, false, null);
        }
    }
}
