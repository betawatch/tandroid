// default package

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lj5 implements yz0 {
    public final /* synthetic */ nl5 a;

    public lj5(nl5 nl5Var) {
        this.a = nl5Var;
    }

    @Override // yz0
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        nl5 nl5Var = this.a;
        if (nl5Var.y3 == 6) {
            SharedPreferences g1 = wp7.g1();
            if (g1.getBoolean("reminderhint", false)) {
                return;
            }
            g1.edit().putBoolean("reminderhint", true).commit();
            if (nl5Var.f2 == null) {
                ms5 ms5Var = new ms5(nl5Var.getContext(), 8);
                nl5Var.f2 = ms5Var;
                ms5Var.setAlpha(0.0f);
                nl5Var.f2.setVisibility(4);
                nl5Var.f2.setShowingDuration(4000L);
                nl5Var.b.addView(nl5Var.f2, hyg.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                nl5Var.f2.setText(oo6.M0(2131742883, null));
                nl5Var.f2.b();
            }
            nl5Var.f2.setExtraTranslationY(-an.m);
            nl5Var.f2.c(nl5Var.u1);
        }
    }

    @Override // yz0
    public final boolean b() {
        return true;
    }
}
