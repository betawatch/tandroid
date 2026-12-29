// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rf5 implements ax7 {
    public final /* synthetic */ long a;
    public final /* synthetic */ LaunchActivity b;
    public final /* synthetic */ j5 c;

    public rf5(long j, LaunchActivity launchActivity, j5 j5Var) {
        this.a = j;
        this.b = launchActivity;
        this.c = j5Var;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        oe2 oe2Var;
        r3c r3cVar;
        if (VoIPService.getSharedInstance() != null) {
            ex7.e().n(this, ex7.w2);
            VoIPService sharedInstance = VoIPService.getSharedInstance();
            if (sharedInstance == null || (oe2Var = sharedInstance.groupCall) == null || (r3cVar = oe2Var.b) == null || r3cVar.id != this.a || this.b.isFinishing()) {
                return;
            }
            og5.O0(this.b, this.c, null, null, false, null);
        }
    }
}
