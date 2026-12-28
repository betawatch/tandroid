// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class u76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ tub d;

    public /* synthetic */ u76(yv1 yv1Var, long j, tub tubVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = j;
        this.d = tubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tub tubVar = this.d;
        long j = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                u41.b0(yv1Var).I(R.raw.stars_send, ki6.M0(2131744447, null), nm.X2(ki6.G((int) j, "StarsSubscriptionCompletedText", tubVar.title))).k(true);
                break;
            default:
                u41.b0(yv1Var).I(R.raw.stars_send, ki6.M0(2131744447, null), nm.X2(ki6.G((int) j, "StarsSubscriptionCompletedText", tubVar.title))).k(true);
                break;
        }
    }
}
