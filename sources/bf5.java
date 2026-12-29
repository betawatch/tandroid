// default package

import android.content.SharedPreferences;
import android.view.TextureView;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bf5 implements yy0, do8 {
    public final /* synthetic */ og5 a;

    public /* synthetic */ bf5(og5 og5Var) {
        this.a = og5Var;
    }

    @Override // do8
    public final TextureView M() {
        return null;
    }

    @Override // yy0
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        og5 og5Var = this.a;
        if (og5Var.y3 == 6) {
            SharedPreferences g1 = mk7.g1();
            if (g1.getBoolean("reminderhint", false)) {
                return;
            }
            g1.edit().putBoolean("reminderhint", true).commit();
            if (og5Var.f2 == null) {
                bn5 bn5Var = new bn5(og5Var.getContext(), 8);
                og5Var.f2 = bn5Var;
                bn5Var.setAlpha(0.0f);
                og5Var.f2.setVisibility(4);
                og5Var.f2.setShowingDuration(4000L);
                og5Var.b.addView(og5Var.f2, euh.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                og5Var.f2.setText(fj6.M0(2131742848, null));
                og5Var.f2.b();
            }
            og5Var.f2.setExtraTranslationY(-nm.m);
            og5Var.f2.c(og5Var.u1);
        }
    }

    @Override // yy0
    public final boolean b() {
        return true;
    }

    @Override // do8
    public final void f0(dc7 dc7Var) {
        this.a.b.invalidate();
    }

    @Override // do8
    public final void i(dc7 dc7Var) {
        og5 og5Var = this.a;
        og5Var.I1.P0(true);
        og5Var.U3.f.p0(nm.M(13.0f), nm.M(13.0f), 0, 0);
        og5Var.b.invalidate();
    }
}
