// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fsc implements ud, csc, ty7, lvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsc b;

    public /* synthetic */ fsc(vsc vscVar, byte b) {
        this.a = b;
        this.b = vscVar;
    }

    @Override // ty7
    public final kbd F0(View view, kbd kbdVar) {
        WindowInsets g = kbdVar.g();
        vsc vscVar = this.b;
        vscVar.r0 = g;
        ((FrameLayout.LayoutParams) vscVar.j0.getLayoutParams()).bottomMargin = vscVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) vscVar.f0.getLayoutParams()).bottomMargin = vscVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) vscVar.I.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) vscVar.J.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) vscVar.L.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop() + am.M(56.0f);
        ((FrameLayout.LayoutParams) vscVar.Y.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop() + am.M(135.0f);
        ((FrameLayout.LayoutParams) vscVar.O.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop() + am.M(17.0f);
        ((FrameLayout.LayoutParams) vscVar.E.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop() + am.M(93.0f);
        ((FrameLayout.LayoutParams) vscVar.P.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) vscVar.S.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop() + am.M(118.0f);
        ((FrameLayout.LayoutParams) vscVar.R.getLayoutParams()).topMargin = vscVar.r0.getSystemWindowInsetTop() + am.M(380.0f);
        ((FrameLayout.LayoutParams) vscVar.a0.getLayoutParams()).bottomMargin = vscVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) vscVar.M0.getLayoutParams()).bottomMargin = vscVar.r0.getSystemWindowInsetBottom();
        vscVar.Z.setInsets(vscVar.r0);
        vscVar.a0.setInsets(vscVar.r0);
        vscVar.s.requestLayout();
        psc pscVar = vscVar.o0;
        if (pscVar != null) {
            pscVar.setBottomPadding(vscVar.r0.getSystemWindowInsetBottom());
        }
        return kbd.b;
    }

    @Override // lvc
    public final void c(mvc mvcVar) {
        byte b = this.a;
        vsc vscVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    am.r(vscVar.S0);
                    vscVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (vscVar.w0.isTouchExplorationEnabled()) {
                        mvcVar.announceForAccessibility(jh6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    vscVar.q0 = vscVar.p0;
                    vscVar.y();
                    break;
                }
                break;
            default:
                am.r(vscVar.S0);
                vscVar.R0 = false;
                if (vscVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    vscVar.t();
                    break;
                } else {
                    vscVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, ru7.m1);
                    break;
                }
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        this.b.u0.b();
    }
}
