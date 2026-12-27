// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class dqe extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dqe(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                gqe gqeVar = ((eqe) this.b).c;
                gqeVar.S = false;
                gqeVar.requestLayout();
                break;
            case 1:
                xse xseVar = (xse) this.b;
                xseVar.R = 0.0f;
                xseVar.S = 0.0f;
                wse wseVar = xseVar.d;
                wseVar.setScaleX(xseVar.a0);
                wseVar.setScaleY(xseVar.a0);
                TextureView textureView = xseVar.e;
                if (textureView != null) {
                    textureView.setScaleX(xseVar.b0);
                    textureView.setScaleY(xseVar.b0);
                }
                xseVar.setTranslationY(0.0f);
                xseVar.setTranslationX(0.0f);
                xseVar.d0 = xseVar.c0;
                xseVar.f0 = null;
                break;
            case 2:
                ate ateVar = (ate) this.b;
                ateVar.U = ateVar.T ? 1.0f : 0.0f;
                ateVar.a(ateVar.V, ateVar.W);
                break;
            case 3:
                ((gte) this.b).c.e();
                an.P3(((gte) this.b).a);
                if (((gte) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((gte) this.b).a.getSystemService("window");
                    ((gte) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((gte) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 4:
                mte mteVar = (mte) this.b;
                AnimatorSet animatorSet = mteVar.U;
                mteVar.N = false;
                mteVar.a0.e = false;
                if (mteVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                mteVar.c();
                break;
            case 5:
                ((ute) this.b).e.setVisibility(8);
                break;
            case 6:
                ((tve) this.b).o();
                break;
            case 7:
                pxe pxeVar = (pxe) this.b;
                if (pxeVar.V0 == animator) {
                    pxeVar.V0 = null;
                    break;
                }
                break;
            case 8:
                nxe nxeVar = (nxe) this.b;
                nxeVar.n = false;
                nxeVar.r = null;
                nxeVar.c.setLayerType(0, null);
                break;
            case 9:
                vxe vxeVar = (vxe) this.b;
                vxeVar.R = 0.0f;
                vxeVar.S = 0.0f;
                vxeVar.f0 = null;
                break;
            case 10:
                vye vyeVar = (vye) this.b;
                vyeVar.M = null;
                vyeVar.m0 = 1.0f;
                vyeVar.l0 = 0.0f;
                vyeVar.k0 = 0.0f;
                vyeVar.b();
                break;
            case 11:
                k0f k0fVar = (k0f) this.b;
                EditTextBoldCursor editTextBoldCursor = k0fVar.b;
                if (k0fVar.s == animator) {
                    k0fVar.s = null;
                    k0fVar.a.setVisibility(k0fVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(k0fVar.H ? 0 : 4);
                    if (k0fVar.H && !k0fVar.I) {
                        editTextBoldCursor.requestFocus();
                        an.J3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 12:
                b1f b1fVar = (b1f) this.b;
                b1fVar.n = null;
                b1fVar.d.setVisibility(b1fVar.x ? 4 : 0);
                b1fVar.f.setVisibility(b1fVar.y ? 0 : 4);
                break;
            case 13:
                ((p5f) this.b).i0 = null;
                break;
            case 14:
                ((r6f) ((pw) this.b).b).c.setVisibility(4);
                break;
            default:
                ((abf) this.b).O = null;
                break;
        }
    }
}
