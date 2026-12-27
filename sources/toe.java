// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class toe implements ve, qoe, v68, dse {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpe b;

    public /* synthetic */ toe(jpe jpeVar, byte b) {
        this.a = b;
        this.b = jpeVar;
    }

    @Override // v68
    public final h8f C1(View view, h8f h8fVar) {
        WindowInsets g = h8fVar.g();
        jpe jpeVar = this.b;
        jpeVar.u0 = g;
        ((FrameLayout.LayoutParams) jpeVar.m0.getLayoutParams()).bottomMargin = jpeVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) jpeVar.i0.getLayoutParams()).bottomMargin = jpeVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) jpeVar.L.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) jpeVar.M.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) jpeVar.O.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop() + an.M(56.0f);
        ((FrameLayout.LayoutParams) jpeVar.b0.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop() + an.M(135.0f);
        ((FrameLayout.LayoutParams) jpeVar.R.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop() + an.M(17.0f);
        ((FrameLayout.LayoutParams) jpeVar.H.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop() + an.M(93.0f);
        ((FrameLayout.LayoutParams) jpeVar.S.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) jpeVar.V.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop() + an.M(118.0f);
        ((FrameLayout.LayoutParams) jpeVar.U.getLayoutParams()).topMargin = jpeVar.u0.getSystemWindowInsetTop() + an.M(380.0f);
        ((FrameLayout.LayoutParams) jpeVar.d0.getLayoutParams()).bottomMargin = jpeVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) jpeVar.P0.getLayoutParams()).bottomMargin = jpeVar.u0.getSystemWindowInsetBottom();
        jpeVar.c0.setInsets(jpeVar.u0);
        jpeVar.d0.setInsets(jpeVar.u0);
        jpeVar.s.requestLayout();
        dpe dpeVar = jpeVar.r0;
        if (dpeVar != null) {
            dpeVar.setBottomPadding(jpeVar.u0.getSystemWindowInsetBottom());
        }
        return h8f.b;
    }

    @Override // dse
    public final void c(ese eseVar) {
        byte b = this.a;
        jpe jpeVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    an.r(jpeVar.V0);
                    jpeVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (jpeVar.z0.isTouchExplorationEnabled()) {
                        eseVar.announceForAccessibility(oo6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    jpeVar.t0 = jpeVar.s0;
                    jpeVar.y();
                    break;
                }
                break;
            default:
                an.r(jpeVar.V0);
                jpeVar.U0 = false;
                if (jpeVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    jpeVar.t();
                    break;
                } else {
                    jpeVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, q28.m1);
                    break;
                }
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        this.b.x0.b();
    }
}
