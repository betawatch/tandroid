// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class osc implements vd, lsc, gz7, uvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ etc b;

    public /* synthetic */ osc(etc etcVar, byte b) {
        this.a = b;
        this.b = etcVar;
    }

    @Override // uvc
    public final void c(vvc vvcVar) {
        byte b = this.a;
        etc etcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(etcVar.S0);
                    etcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (etcVar.w0.isTouchExplorationEnabled()) {
                        vvcVar.announceForAccessibility(kh6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    etcVar.q0 = etcVar.p0;
                    etcVar.y();
                    break;
                }
                break;
            default:
                bm.r(etcVar.S0);
                etcVar.R0 = false;
                if (etcVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    etcVar.t();
                    break;
                } else {
                    etcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, dv7.m1);
                    break;
                }
        }
    }

    @Override // gz7
    public final sbd f0(View view, sbd sbdVar) {
        WindowInsets g = sbdVar.g();
        etc etcVar = this.b;
        etcVar.r0 = g;
        ((FrameLayout.LayoutParams) etcVar.j0.getLayoutParams()).bottomMargin = etcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) etcVar.f0.getLayoutParams()).bottomMargin = etcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) etcVar.I.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) etcVar.J.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) etcVar.L.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) etcVar.Y.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) etcVar.O.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) etcVar.E.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) etcVar.P.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) etcVar.S.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) etcVar.R.getLayoutParams()).topMargin = etcVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) etcVar.a0.getLayoutParams()).bottomMargin = etcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) etcVar.M0.getLayoutParams()).bottomMargin = etcVar.r0.getSystemWindowInsetBottom();
        etcVar.Z.setInsets(etcVar.r0);
        etcVar.a0.setInsets(etcVar.r0);
        etcVar.s.requestLayout();
        ysc yscVar = etcVar.o0;
        if (yscVar != null) {
            yscVar.setBottomPadding(etcVar.r0.getSystemWindowInsetBottom());
        }
        return sbd.b;
    }

    @Override // vd
    public final void m(de deVar, int i) {
        this.b.u0.b();
    }
}
