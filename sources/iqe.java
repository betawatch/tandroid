// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iqe implements ve, fqe, s78, ste {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yqe b;

    public /* synthetic */ iqe(yqe yqeVar, byte b) {
        this.a = b;
        this.b = yqeVar;
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        WindowInsets g = w9fVar.g();
        yqe yqeVar = this.b;
        yqeVar.u0 = g;
        ((FrameLayout.LayoutParams) yqeVar.m0.getLayoutParams()).bottomMargin = yqeVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yqeVar.i0.getLayoutParams()).bottomMargin = yqeVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yqeVar.L.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yqeVar.M.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yqeVar.O.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop() + an.M(56.0f);
        ((FrameLayout.LayoutParams) yqeVar.b0.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop() + an.M(135.0f);
        ((FrameLayout.LayoutParams) yqeVar.R.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop() + an.M(17.0f);
        ((FrameLayout.LayoutParams) yqeVar.H.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop() + an.M(93.0f);
        ((FrameLayout.LayoutParams) yqeVar.S.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yqeVar.V.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop() + an.M(118.0f);
        ((FrameLayout.LayoutParams) yqeVar.U.getLayoutParams()).topMargin = yqeVar.u0.getSystemWindowInsetTop() + an.M(380.0f);
        ((FrameLayout.LayoutParams) yqeVar.d0.getLayoutParams()).bottomMargin = yqeVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yqeVar.P0.getLayoutParams()).bottomMargin = yqeVar.u0.getSystemWindowInsetBottom();
        yqeVar.c0.setInsets(yqeVar.u0);
        yqeVar.d0.setInsets(yqeVar.u0);
        yqeVar.s.requestLayout();
        sqe sqeVar = yqeVar.r0;
        if (sqeVar != null) {
            sqeVar.setBottomPadding(yqeVar.u0.getSystemWindowInsetBottom());
        }
        return w9f.b;
    }

    @Override // ste
    public final void c(tte tteVar) {
        byte b = this.a;
        yqe yqeVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    an.r(yqeVar.V0);
                    yqeVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (yqeVar.z0.isTouchExplorationEnabled()) {
                        tteVar.announceForAccessibility(qo6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    yqeVar.t0 = yqeVar.s0;
                    yqeVar.y();
                    break;
                }
                break;
            default:
                an.r(yqeVar.V0);
                yqeVar.U0 = false;
                if (yqeVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    yqeVar.t();
                    break;
                } else {
                    yqeVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, e38.m1);
                    break;
                }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.b.x0.b();
    }
}
