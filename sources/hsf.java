// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.TextureView;
import android.view.WindowManager;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hsf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hsf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                isf isfVar = (isf) this.b;
                isfVar.i = false;
                isfVar.l.setAlpha(35);
                isfVar.k.setAlpha(jq7.m1);
                isfVar.j.setAlpha(35);
                isfVar.c();
                break;
            case 1:
                usf usfVar = ((ssf) this.b).c;
                usfVar.S = false;
                usfVar.requestLayout();
                break;
            case 2:
                fvf fvfVar = (fvf) this.b;
                fvfVar.R = 0.0f;
                fvfVar.S = 0.0f;
                evf evfVar = fvfVar.d;
                evfVar.setScaleX(fvfVar.a0);
                evfVar.setScaleY(fvfVar.a0);
                TextureView textureView = fvfVar.e;
                if (textureView != null) {
                    textureView.setScaleX(fvfVar.b0);
                    textureView.setScaleY(fvfVar.b0);
                }
                fvfVar.setTranslationY(0.0f);
                fvfVar.setTranslationX(0.0f);
                fvfVar.d0 = fvfVar.c0;
                fvfVar.f0 = null;
                break;
            case 3:
                ivf ivfVar = (ivf) this.b;
                ivfVar.U = ivfVar.T ? 1.0f : 0.0f;
                ivfVar.a(ivfVar.V, ivfVar.W);
                break;
            case 4:
                ((ovf) this.b).c.e();
                pm.P3(((ovf) this.b).a);
                if (((ovf) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((ovf) this.b).a.getSystemService("window");
                    ((ovf) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((ovf) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 5:
                uvf uvfVar = (uvf) this.b;
                AnimatorSet animatorSet = uvfVar.U;
                uvfVar.N = false;
                uvfVar.a0.e = false;
                if (uvfVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                uvfVar.c();
                break;
            case 6:
                ((cwf) this.b).e.setVisibility(8);
                break;
            case 7:
            default:
                super.onAnimationEnd(animator);
                break;
            case 8:
                ((byf) this.b).o();
                break;
            case 9:
                szf szfVar = (szf) this.b;
                if (szfVar.V0 == animator) {
                    szfVar.V0 = null;
                    break;
                }
                break;
            case 10:
                qzf qzfVar = (qzf) this.b;
                qzfVar.n = false;
                qzfVar.r = null;
                qzfVar.c.setLayerType(0, null);
                break;
            case 11:
                yzf yzfVar = (yzf) this.b;
                yzfVar.R = 0.0f;
                yzfVar.S = 0.0f;
                yzfVar.f0 = null;
                break;
            case 12:
                x0g x0gVar = (x0g) this.b;
                x0gVar.M = null;
                x0gVar.m0 = 1.0f;
                x0gVar.l0 = 0.0f;
                x0gVar.k0 = 0.0f;
                x0gVar.b();
                break;
            case 13:
                l2g l2gVar = (l2g) this.b;
                EditTextBoldCursor editTextBoldCursor = l2gVar.b;
                if (l2gVar.s == animator) {
                    l2gVar.s = null;
                    l2gVar.a.setVisibility(l2gVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(l2gVar.H ? 0 : 4);
                    if (l2gVar.H && !l2gVar.I) {
                        editTextBoldCursor.requestFocus();
                        pm.J3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 14:
                a3g a3gVar = (a3g) this.b;
                a3gVar.n = null;
                a3gVar.d.setVisibility(a3gVar.x ? 4 : 0);
                a3gVar.f.setVisibility(a3gVar.y ? 0 : 4);
                break;
            case 15:
                ((i7g) this.b).i0 = null;
                break;
            case 16:
                ((i8g) ((aw) this.b).b).c.setVisibility(4);
                break;
            case 17:
                ((qcg) this.b).O = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        switch (this.a) {
            case 7:
                fxf fxfVar = (fxf) this.b;
                fxfVar.e = fxfVar.c;
                fxfVar.f = fxfVar.d;
                SecureRandom secureRandom = Utilities.b;
                fxfVar.c = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
                fxfVar.d = pm.M(12.0f) + secureRandom.nextInt(pm.M(16.0f));
                ValueAnimator valueAnimator = fxfVar.b;
                if (valueAnimator != null) {
                    valueAnimator.start();
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator, z);
                break;
        }
    }
}
