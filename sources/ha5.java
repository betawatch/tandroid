// default package

import android.content.SharedPreferences;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ha5 implements tx0 {
    public final /* synthetic */ jc5 a;

    public ha5(jc5 jc5Var) {
        this.a = jc5Var;
    }

    @Override // tx0
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        jc5 jc5Var = this.a;
        if (jc5Var.v3 == 6) {
            SharedPreferences e1 = fg7.e1();
            if (e1.getBoolean("reminderhint", false)) {
                return;
            }
            e1.edit().putBoolean("reminderhint", true).commit();
            if (jc5Var.c2 == null) {
                lj5 lj5Var = new lj5(jc5Var.getContext(), 8);
                jc5Var.c2 = lj5Var;
                lj5Var.setAlpha(0.0f);
                jc5Var.c2.setVisibility(4);
                jc5Var.c2.setShowingDuration(4000L);
                jc5Var.b.addView(jc5Var.c2, vxe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                jc5Var.c2.setText(ue6.M0(2131743077, null));
                jc5Var.c2.b();
            }
            jc5Var.c2.setExtraTranslationY(-gl.m);
            jc5Var.c2.c(jc5Var.r1);
        }
    }

    @Override // tx0
    public final boolean b() {
        return true;
    }
}
