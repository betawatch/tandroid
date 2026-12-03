// default package

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bb5 implements fy0 {
    public final /* synthetic */ dd5 a;

    public bb5(dd5 dd5Var) {
        this.a = dd5Var;
    }

    @Override // fy0
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        dd5 dd5Var = this.a;
        if (dd5Var.v3 == 6) {
            SharedPreferences e1 = yg7.e1();
            if (e1.getBoolean("reminderhint", false)) {
                return;
            }
            e1.edit().putBoolean("reminderhint", true).commit();
            if (dd5Var.c2 == null) {
                fk5 fk5Var = new fk5(dd5Var.getContext(), 8);
                dd5Var.c2 = fk5Var;
                fk5Var.setAlpha(0.0f);
                dd5Var.c2.setVisibility(4);
                dd5Var.c2.setShowingDuration(4000L);
                dd5Var.b.addView(dd5Var.c2, sye.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                dd5Var.c2.setText(of6.M0(2131743076, null));
                dd5Var.c2.b();
            }
            dd5Var.c2.setExtraTranslationY(-ol.m);
            dd5Var.c2.c(dd5Var.r1);
        }
    }

    @Override // fy0
    public final boolean b() {
        return true;
    }
}
