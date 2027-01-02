// default package

import org.telegram.messenger.beta.R;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class i26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ jlb d;

    public /* synthetic */ i26(ku1 ku1Var, long j, jlb jlbVar, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = j;
        this.d = jlbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jlb jlbVar = this.d;
        long j = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                d41.b0(ku1Var).I(R.raw.stars_send, md6.M0(2131744408, null), pm.X2(md6.G((int) j, "StarsSubscriptionCompletedText", jlbVar.title))).k(true);
                break;
            default:
                d41.b0(ku1Var).I(R.raw.stars_send, md6.M0(2131744408, null), pm.X2(md6.G((int) j, "StarsSubscriptionCompletedText", jlbVar.title))).k(true);
                break;
        }
    }
}
