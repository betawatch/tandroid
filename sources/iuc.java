// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iuc implements vd, fuc, wz7, pxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yuc b;

    public /* synthetic */ iuc(yuc yucVar, byte b) {
        this.a = b;
        this.b = yucVar;
    }

    @Override // pxc
    public final void c(qxc qxcVar) {
        byte b = this.a;
        yuc yucVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(yucVar.S0);
                    yucVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (yucVar.w0.isTouchExplorationEnabled()) {
                        qxcVar.announceForAccessibility(ii6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    yucVar.q0 = yucVar.p0;
                    yucVar.y();
                    break;
                }
                break;
            default:
                bm.r(yucVar.S0);
                yucVar.R0 = false;
                if (yucVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    yucVar.t();
                    break;
                } else {
                    yucVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, sv7.m1);
                    break;
                }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.b.u0.b();
    }

    @Override // wz7
    public final pdd r1(View view, pdd pddVar) {
        WindowInsets g = pddVar.g();
        yuc yucVar = this.b;
        yucVar.r0 = g;
        ((FrameLayout.LayoutParams) yucVar.j0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yucVar.f0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yucVar.I.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yucVar.J.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yucVar.L.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) yucVar.Y.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) yucVar.O.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) yucVar.E.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) yucVar.P.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) yucVar.S.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) yucVar.R.getLayoutParams()).topMargin = yucVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) yucVar.a0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) yucVar.M0.getLayoutParams()).bottomMargin = yucVar.r0.getSystemWindowInsetBottom();
        yucVar.Z.setInsets(yucVar.r0);
        yucVar.a0.setInsets(yucVar.r0);
        yucVar.s.requestLayout();
        suc sucVar = yucVar.o0;
        if (sucVar != null) {
            sucVar.setBottomPadding(yucVar.r0.getSystemWindowInsetBottom());
        }
        return pdd.b;
    }
}
