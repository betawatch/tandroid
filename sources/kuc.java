// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kuc implements vd, huc, yz7, rxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ avc b;

    public /* synthetic */ kuc(avc avcVar, byte b) {
        this.a = b;
        this.b = avcVar;
    }

    @Override // rxc
    public final void c(sxc sxcVar) {
        byte b = this.a;
        avc avcVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    bm.r(avcVar.S0);
                    avcVar.R0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (avcVar.w0.isTouchExplorationEnabled()) {
                        sxcVar.announceForAccessibility(ki6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    avcVar.q0 = avcVar.p0;
                    avcVar.y();
                    break;
                }
                break;
            default:
                bm.r(avcVar.S0);
                avcVar.R0 = false;
                if (avcVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    avcVar.t();
                    break;
                } else {
                    avcVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, uv7.m1);
                    break;
                }
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        this.b.u0.b();
    }

    @Override // yz7
    public final rdd r1(View view, rdd rddVar) {
        WindowInsets g = rddVar.g();
        avc avcVar = this.b;
        avcVar.r0 = g;
        ((FrameLayout.LayoutParams) avcVar.j0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) avcVar.f0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) avcVar.I.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) avcVar.J.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) avcVar.L.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(56.0f);
        ((FrameLayout.LayoutParams) avcVar.Y.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(135.0f);
        ((FrameLayout.LayoutParams) avcVar.O.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(17.0f);
        ((FrameLayout.LayoutParams) avcVar.E.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(93.0f);
        ((FrameLayout.LayoutParams) avcVar.P.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) avcVar.S.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(118.0f);
        ((FrameLayout.LayoutParams) avcVar.R.getLayoutParams()).topMargin = avcVar.r0.getSystemWindowInsetTop() + bm.M(380.0f);
        ((FrameLayout.LayoutParams) avcVar.a0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) avcVar.M0.getLayoutParams()).bottomMargin = avcVar.r0.getSystemWindowInsetBottom();
        avcVar.Z.setInsets(avcVar.r0);
        avcVar.a0.setInsets(avcVar.r0);
        avcVar.s.requestLayout();
        uuc uucVar = avcVar.o0;
        if (uucVar != null) {
            uucVar.setBottomPadding(avcVar.r0.getSystemWindowInsetBottom());
        }
        return rdd.b;
    }
}
