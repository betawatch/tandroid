// default package

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lb5 implements gy0 {
    public final /* synthetic */ nd5 a;

    public lb5(nd5 nd5Var) {
        this.a = nd5Var;
    }

    @Override // gy0
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        nd5 nd5Var = this.a;
        if (nd5Var.v3 == 6) {
            SharedPreferences e1 = kh7.e1();
            if (e1.getBoolean("reminderhint", false)) {
                return;
            }
            e1.edit().putBoolean("reminderhint", true).commit();
            if (nd5Var.c2 == null) {
                pk5 pk5Var = new pk5(nd5Var.getContext(), 8);
                nd5Var.c2 = pk5Var;
                pk5Var.setAlpha(0.0f);
                nd5Var.c2.setVisibility(4);
                nd5Var.c2.setShowingDuration(4000L);
                nd5Var.b.addView(nd5Var.c2, j0f.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                nd5Var.c2.setText(ag6.M0(2131743031, null));
                nd5Var.c2.b();
            }
            nd5Var.c2.setExtraTranslationY(-pl.m);
            nd5Var.c2.c(nd5Var.r1);
        }
    }

    @Override // gy0
    public final boolean b() {
        return true;
    }
}
