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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fkf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fkf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                gkf gkfVar = (gkf) this.b;
                gkfVar.i = false;
                gkfVar.l.setAlpha(35);
                gkfVar.k.setAlpha(ex7.m1);
                gkfVar.j.setAlpha(35);
                gkfVar.c();
                break;
            case 1:
                skf skfVar = ((qkf) this.b).c;
                skfVar.S = false;
                skfVar.requestLayout();
                break;
            case 2:
                enf enfVar = (enf) this.b;
                enfVar.R = 0.0f;
                enfVar.S = 0.0f;
                dnf dnfVar = enfVar.d;
                dnfVar.setScaleX(enfVar.a0);
                dnfVar.setScaleY(enfVar.a0);
                TextureView textureView = enfVar.e;
                if (textureView != null) {
                    textureView.setScaleX(enfVar.b0);
                    textureView.setScaleY(enfVar.b0);
                }
                enfVar.setTranslationY(0.0f);
                enfVar.setTranslationX(0.0f);
                enfVar.d0 = enfVar.c0;
                enfVar.f0 = null;
                break;
            case 3:
                hnf hnfVar = (hnf) this.b;
                hnfVar.U = hnfVar.T ? 1.0f : 0.0f;
                hnfVar.a(hnfVar.V, hnfVar.W);
                break;
            case 4:
                ((nnf) this.b).c.e();
                nm.P3(((nnf) this.b).a);
                if (((nnf) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((nnf) this.b).a.getSystemService("window");
                    ((nnf) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((nnf) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 5:
                tnf tnfVar = (tnf) this.b;
                AnimatorSet animatorSet = tnfVar.U;
                tnfVar.N = false;
                tnfVar.a0.e = false;
                if (tnfVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                tnfVar.c();
                break;
            case 6:
                ((bof) this.b).e.setVisibility(8);
                break;
            case 7:
            default:
                super.onAnimationEnd(animator);
                break;
            case 8:
                ((aqf) this.b).o();
                break;
            case 9:
                wrf wrfVar = (wrf) this.b;
                if (wrfVar.V0 == animator) {
                    wrfVar.V0 = null;
                    break;
                }
                break;
            case 10:
                urf urfVar = (urf) this.b;
                urfVar.n = false;
                urfVar.r = null;
                urfVar.c.setLayerType(0, null);
                break;
            case 11:
                csf csfVar = (csf) this.b;
                csfVar.R = 0.0f;
                csfVar.S = 0.0f;
                csfVar.f0 = null;
                break;
            case 12:
                btf btfVar = (btf) this.b;
                btfVar.M = null;
                btfVar.m0 = 1.0f;
                btfVar.l0 = 0.0f;
                btfVar.k0 = 0.0f;
                btfVar.b();
                break;
            case 13:
                quf qufVar = (quf) this.b;
                EditTextBoldCursor editTextBoldCursor = qufVar.b;
                if (qufVar.s == animator) {
                    qufVar.s = null;
                    qufVar.a.setVisibility(qufVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(qufVar.H ? 0 : 4);
                    if (qufVar.H && !qufVar.I) {
                        editTextBoldCursor.requestFocus();
                        nm.J3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 14:
                fvf fvfVar = (fvf) this.b;
                fvfVar.n = null;
                fvfVar.d.setVisibility(fvfVar.x ? 4 : 0);
                fvfVar.f.setVisibility(fvfVar.y ? 0 : 4);
                break;
            case 15:
                ((vzf) this.b).i0 = null;
                break;
            case 16:
                ((w0g) ((bw) this.b).b).c.setVisibility(4);
                break;
            case 17:
                ((e5g) this.b).O = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        switch (this.a) {
            case 7:
                epf epfVar = (epf) this.b;
                epfVar.e = epfVar.c;
                epfVar.f = epfVar.d;
                SecureRandom secureRandom = Utilities.b;
                epfVar.c = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                epfVar.d = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                ValueAnimator valueAnimator = epfVar.b;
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
