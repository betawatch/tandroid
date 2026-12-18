// default package

import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import org.telegram.messenger.voip.VoIPService;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s4d implements wd, p4d, i68, a8d {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i5d b;

    public /* synthetic */ s4d(i5d i5dVar, byte b) {
        this.a = b;
        this.b = i5dVar;
    }

    @Override // i68
    public final cod J0(View view, cod codVar) {
        WindowInsets g = codVar.g();
        i5d i5dVar = this.b;
        i5dVar.u0 = g;
        ((FrameLayout.LayoutParams) i5dVar.m0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) i5dVar.i0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) i5dVar.L.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) i5dVar.M.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) i5dVar.O.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(56.0f);
        ((FrameLayout.LayoutParams) i5dVar.b0.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(135.0f);
        ((FrameLayout.LayoutParams) i5dVar.R.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(17.0f);
        ((FrameLayout.LayoutParams) i5dVar.H.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(93.0f);
        ((FrameLayout.LayoutParams) i5dVar.S.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop();
        ((FrameLayout.LayoutParams) i5dVar.V.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(118.0f);
        ((FrameLayout.LayoutParams) i5dVar.U.getLayoutParams()).topMargin = i5dVar.u0.getSystemWindowInsetTop() + cm.M(380.0f);
        ((FrameLayout.LayoutParams) i5dVar.d0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        ((FrameLayout.LayoutParams) i5dVar.P0.getLayoutParams()).bottomMargin = i5dVar.u0.getSystemWindowInsetBottom();
        i5dVar.c0.setInsets(i5dVar.u0);
        i5dVar.d0.setInsets(i5dVar.u0);
        i5dVar.s.requestLayout();
        c5d c5dVar = i5dVar.r0;
        if (c5dVar != null) {
            c5dVar.setBottomPadding(i5dVar.u0.getSystemWindowInsetBottom());
        }
        return cod.b;
    }

    @Override // a8d
    public final void c(b8d b8dVar) {
        byte b = this.a;
        i5d i5dVar = this.b;
        switch (b) {
            case 4:
                VoIPService sharedInstance = VoIPService.getSharedInstance();
                if (sharedInstance != null) {
                    cm.r(i5dVar.V0);
                    i5dVar.U0 = false;
                    boolean isMicMute = sharedInstance.isMicMute();
                    boolean z = !isMicMute;
                    if (i5dVar.z0.isTouchExplorationEnabled()) {
                        b8dVar.announceForAccessibility(on6.M0(!isMicMute ? 2131754724 : 2131754723, null));
                    }
                    sharedInstance.setMicMute(z, false, true);
                    i5dVar.t0 = i5dVar.s0;
                    i5dVar.y();
                    break;
                }
                break;
            default:
                cm.r(i5dVar.V0);
                i5dVar.U0 = false;
                if (i5dVar.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    i5dVar.t();
                    break;
                } else {
                    i5dVar.b.requestPermissions(new String[]{"android.permission.CAMERA"}, v18.m1);
                    break;
                }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        this.b.x0.b();
    }
}
