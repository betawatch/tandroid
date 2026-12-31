// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class m46 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ iqb d;

    public /* synthetic */ m46(wu1 wu1Var, long j, iqb iqbVar, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = j;
        this.d = iqbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        iqb iqbVar = this.d;
        long j = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                j41.b0(wu1Var).I(R.raw.stars_send, rf6.M0(2131744412, null), pm.X2(rf6.G((int) j, "StarsSubscriptionCompletedText", iqbVar.title))).k(true);
                break;
            default:
                j41.b0(wu1Var).I(R.raw.stars_send, rf6.M0(2131744412, null), pm.X2(rf6.G((int) j, "StarsSubscriptionCompletedText", iqbVar.title))).k(true);
                break;
        }
    }
}
