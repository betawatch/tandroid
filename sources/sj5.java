// default package

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sj5 implements c01 {
    public final /* synthetic */ ul5 a;

    public sj5(ul5 ul5Var) {
        this.a = ul5Var;
    }

    @Override // c01
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        ul5 ul5Var = this.a;
        if (ul5Var.y3 == 6) {
            SharedPreferences g1 = cq7.g1();
            if (g1.getBoolean("reminderhint", false)) {
                return;
            }
            g1.edit().putBoolean("reminderhint", true).commit();
            if (ul5Var.f2 == null) {
                ts5 ts5Var = new ts5(ul5Var.getContext(), 8);
                ul5Var.f2 = ts5Var;
                ts5Var.setAlpha(0.0f);
                ul5Var.f2.setVisibility(4);
                ul5Var.f2.setShowingDuration(4000L);
                ul5Var.b.addView(ul5Var.f2, eff.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                ul5Var.f2.setText(uo6.M0(2131742883, null));
                ul5Var.f2.b();
            }
            ul5Var.f2.setExtraTranslationY(-cn.m);
            ul5Var.f2.c(ul5Var.u1);
        }
    }

    @Override // c01
    public final boolean b() {
        return true;
    }
}
