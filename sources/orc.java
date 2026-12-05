// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class orc implements nd, lrc, ux7, uuc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ esc b;

    public /* synthetic */ orc(esc escVar, byte b) {
        this.a = b;
        this.b = escVar;
    }

    @Override // ux7
    public final tad A0(View view, tad tadVar) {
        WindowInsets g = tadVar.g();
        esc escVar = this.b;
        escVar.r0 = g;
        ((FrameLayout.LayoutParams) escVar.j0.getLayoutParams()).bottomMargin = escVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) escVar.f0.getLayoutParams()).bottomMargin = escVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) escVar.I.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) escVar.J.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) escVar.L.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop() + pl.M(56.0f);
        ((FrameLayout.LayoutParams) escVar.Y.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop() + pl.M(135.0f);
        ((FrameLayout.LayoutParams) escVar.O.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop() + pl.M(17.0f);
        ((FrameLayout.LayoutParams) escVar.E.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop() + pl.M(93.0f);
        ((FrameLayout.LayoutParams) escVar.P.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) escVar.S.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop() + pl.M(118.0f);
        ((FrameLayout.LayoutParams) escVar.R.getLayoutParams()).topMargin = escVar.r0.getSystemWindowInsetTop() + pl.M(380.0f);
        ((FrameLayout.LayoutParams) escVar.a0.getLayoutParams()).bottomMargin = escVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) escVar.M0.getLayoutParams()).bottomMargin = escVar.r0.getSystemWindowInsetBottom();
        escVar.Z.setInsets(escVar.r0);
        escVar.a0.setInsets(escVar.r0);
        escVar.s.requestLayout();
        yrc yrcVar = escVar.o0;
        if (yrcVar != null) {
            yrcVar.setBottomPadding(escVar.r0.getSystemWindowInsetBottom());
        }
        return tad.b;
    }

    @Override // uuc
    public final void c(vuc vucVar) {
        byte b = this.a;
        esc escVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    pl.r(escVar.S0);
                    escVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (escVar.w0.isTouchExplorationEnabled()) {
                        vucVar.announceForAccessibility(ag6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    escVar.q0 = escVar.p0;
                    escVar.y();
                    break;
                }
                break;
            default:
                pl.r(escVar.S0);
                escVar.R0 = false;
                if (escVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    escVar.t();
                    break;
                } else {
                    escVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, rt7.m1);
                    break;
                }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        this.b.u0.b();
    }
}
