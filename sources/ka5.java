// default package

import android.content.SharedPreferences;
import android.view.TextureView;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ka5 implements iy0, pg8 {
    public final /* synthetic */ vb5 a;

    public /* synthetic */ ka5(vb5 vb5Var) {
        this.a = vb5Var;
    }

    @Override // iy0
    public final void a() {
        CountDownLatch groupCallBottomSheetLatch;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && (groupCallBottomSheetLatch = sharedInstance.getGroupCallBottomSheetLatch()) != null) {
            groupCallBottomSheetLatch.countDown();
        }
        vb5 vb5Var = this.a;
        if (vb5Var.y3 == 6) {
            SharedPreferences g1 = rd7.g1();
            if (g1.getBoolean("reminderhint", false)) {
                return;
            }
            g1.edit().putBoolean("reminderhint", true).commit();
            if (vb5Var.f2 == null) {
                zh5 zh5Var = new zh5(vb5Var.getContext(), 8);
                vb5Var.f2 = zh5Var;
                zh5Var.setAlpha(0.0f);
                vb5Var.f2.setVisibility(4);
                vb5Var.f2.setShowingDuration(4000L);
                vb5Var.b.addView(vb5Var.f2, f2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
                vb5Var.f2.setText(md6.M0(2131742784, null));
                vb5Var.f2.b();
            }
            vb5Var.f2.setExtraTranslationY(-pm.m);
            vb5Var.f2.c(vb5Var.u1);
        }
    }

    @Override // iy0
    public final boolean b() {
        return true;
    }

    @Override // pg8
    public final void d(n57 n57Var) {
        vb5 vb5Var = this.a;
        vb5Var.I1.P0(true);
        vb5Var.U3.f.p0(pm.M(13.0f), pm.M(13.0f), 0, 0);
        vb5Var.b.invalidate();
    }

    @Override // pg8
    public final TextureView p() {
        return null;
    }

    @Override // pg8
    public final void s(n57 n57Var) {
        this.a.b.invalidate();
    }
}
