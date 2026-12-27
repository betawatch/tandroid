// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ooe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ooe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                roe roeVar = ((poe) this.b).c;
                roeVar.S = false;
                roeVar.requestLayout();
                break;
            case 1:
                ire ireVar = (ire) this.b;
                ireVar.R = 0.0f;
                ireVar.S = 0.0f;
                hre hreVar = ireVar.d;
                hreVar.setScaleX(ireVar.a0);
                hreVar.setScaleY(ireVar.a0);
                TextureView textureView = ireVar.e;
                if (textureView != null) {
                    textureView.setScaleX(ireVar.b0);
                    textureView.setScaleY(ireVar.b0);
                }
                ireVar.setTranslationY(0.0f);
                ireVar.setTranslationX(0.0f);
                ireVar.d0 = ireVar.c0;
                ireVar.f0 = null;
                break;
            case 2:
                lre lreVar = (lre) this.b;
                lreVar.U = lreVar.T ? 1.0f : 0.0f;
                lreVar.a(lreVar.V, lreVar.W);
                break;
            case 3:
                ((rre) this.b).c.e();
                an.P3(((rre) this.b).a);
                if (((rre) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((rre) this.b).a.getSystemService("window");
                    ((rre) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((rre) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 4:
                xre xreVar = (xre) this.b;
                AnimatorSet animatorSet = xreVar.U;
                xreVar.N = false;
                xreVar.a0.e = false;
                if (xreVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                xreVar.c();
                break;
            case 5:
                ((fse) this.b).e.setVisibility(8);
                break;
            case 6:
                ((fue) this.b).o();
                break;
            case 7:
                bwe bweVar = (bwe) this.b;
                if (bweVar.V0 == animator) {
                    bweVar.V0 = null;
                    break;
                }
                break;
            case 8:
                zve zveVar = (zve) this.b;
                zveVar.n = false;
                zveVar.r = null;
                zveVar.c.setLayerType(0, null);
                break;
            case 9:
                hwe hweVar = (hwe) this.b;
                hweVar.R = 0.0f;
                hweVar.S = 0.0f;
                hweVar.f0 = null;
                break;
            case 10:
                gxe gxeVar = (gxe) this.b;
                gxeVar.M = null;
                gxeVar.m0 = 1.0f;
                gxeVar.l0 = 0.0f;
                gxeVar.k0 = 0.0f;
                gxeVar.b();
                break;
            case 11:
                wye wyeVar = (wye) this.b;
                EditTextBoldCursor editTextBoldCursor = wyeVar.b;
                if (wyeVar.s == animator) {
                    wyeVar.s = null;
                    wyeVar.a.setVisibility(wyeVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(wyeVar.H ? 0 : 4);
                    if (wyeVar.H && !wyeVar.I) {
                        editTextBoldCursor.requestFocus();
                        an.J3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 12:
                mze mzeVar = (mze) this.b;
                mzeVar.n = null;
                mzeVar.d.setVisibility(mzeVar.x ? 4 : 0);
                mzeVar.f.setVisibility(mzeVar.y ? 0 : 4);
                break;
            case 13:
                ((a4f) this.b).i0 = null;
                break;
            case 14:
                ((c5f) ((pw) this.b).b).c.setVisibility(4);
                break;
            default:
                ((l9f) this.b).O = null;
                break;
        }
    }
}
