// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b7d implements we, y6d, x78, mad {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r7d b;

    public /* synthetic */ b7d(r7d r7dVar, byte b) {
        this.a = b;
        this.b = r7dVar;
    }

    @Override // x78
    public final rqd A1(View view, rqd rqdVar) {
        WindowInsets g = rqdVar.g();
        r7d r7dVar = this.b;
        r7dVar.u0 = g;
        ((FrameLayout.LayoutParams) r7dVar.m0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) r7dVar.i0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) r7dVar.L.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) r7dVar.M.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) r7dVar.O.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(56.0f);
        ((FrameLayout.LayoutParams) r7dVar.b0.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(135.0f);
        ((FrameLayout.LayoutParams) r7dVar.R.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(17.0f);
        ((FrameLayout.LayoutParams) r7dVar.H.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(93.0f);
        ((FrameLayout.LayoutParams) r7dVar.S.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) r7dVar.V.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(118.0f);
        ((FrameLayout.LayoutParams) r7dVar.U.getLayoutParams()).topMargin = r7dVar.u0.getSystemWindowInsetTop() + cn.M(380.0f);
        ((FrameLayout.LayoutParams) r7dVar.d0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) r7dVar.P0.getLayoutParams()).bottomMargin = r7dVar.u0.getSystemWindowInsetBottom();
        r7dVar.c0.setInsets(r7dVar.u0);
        r7dVar.d0.setInsets(r7dVar.u0);
        r7dVar.s.requestLayout();
        l7d l7dVar = r7dVar.r0;
        if (l7dVar != null) {
            l7dVar.setBottomPadding(r7dVar.u0.getSystemWindowInsetBottom());
        }
        return rqd.b;
    }

    @Override // mad
    public final void c(nad nadVar) {
        byte b = this.a;
        r7d r7dVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    cn.r(r7dVar.V0);
                    r7dVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (r7dVar.z0.isTouchExplorationEnabled()) {
                        nadVar.announceForAccessibility(xo6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    r7dVar.t0 = r7dVar.s0;
                    r7dVar.y();
                    break;
                }
                break;
            default:
                cn.r(r7dVar.V0);
                r7dVar.U0 = false;
                if (r7dVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    r7dVar.t();
                    break;
                } else {
                    r7dVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, j38.m1);
                    break;
                }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        this.b.x0.b();
    }
}
