// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class dc5 implements as7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ k5 c;

    public dc5(long j, LaunchActivity launchActivity, k5 k5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = k5Var;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        le2 le2Var;
        TLRPC.GroupCall groupCall;
        if (VoIPService.getSharedInstance() != null) {
            es7.e().n(this, es7.u2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (le2Var = sharedInstance.groupCall) == null || (groupCall = le2Var.b) == null || groupCall.id != this.a || this.b.isFinishing()) {
                return;
            }
            ed5.N0(this.b, this.c, null, null, false, null);
        }
    }
}
