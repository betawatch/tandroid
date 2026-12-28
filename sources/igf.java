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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class igf extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ igf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                jgf jgfVar = (jgf) this.b;
                jgfVar.i = false;
                jgfVar.l.setAlpha(35);
                jgfVar.k.setAlpha(yv7.m1);
                jgfVar.j.setAlpha(35);
                jgfVar.c();
                break;
            case 1:
                ugf ugfVar = ((sgf) this.b).c;
                ugfVar.S = false;
                ugfVar.requestLayout();
                break;
            case 2:
                jjf jjfVar = (jjf) this.b;
                jjfVar.R = 0.0f;
                jjfVar.S = 0.0f;
                ijf ijfVar = jjfVar.d;
                ijfVar.setScaleX(jjfVar.a0);
                ijfVar.setScaleY(jjfVar.a0);
                TextureView textureView = jjfVar.e;
                if (textureView != null) {
                    textureView.setScaleX(jjfVar.b0);
                    textureView.setScaleY(jjfVar.b0);
                }
                jjfVar.setTranslationY(0.0f);
                jjfVar.setTranslationX(0.0f);
                jjfVar.d0 = jjfVar.c0;
                jjfVar.f0 = null;
                break;
            case 3:
                mjf mjfVar = (mjf) this.b;
                mjfVar.U = mjfVar.T ? 1.0f : 0.0f;
                mjfVar.a(mjfVar.V, mjfVar.W);
                break;
            case 4:
                ((sjf) this.b).c.e();
                nm.P3(((sjf) this.b).a);
                if (((sjf) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((sjf) this.b).a.getSystemService("window");
                    ((sjf) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((sjf) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 5:
                yjf yjfVar = (yjf) this.b;
                AnimatorSet animatorSet = yjfVar.U;
                yjfVar.N = false;
                yjfVar.a0.e = false;
                if (yjfVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                yjfVar.c();
                break;
            case 6:
                ((gkf) this.b).e.setVisibility(8);
                break;
            case 7:
            default:
                super.onAnimationEnd(animator);
                break;
            case 8:
                ((gmf) this.b).o();
                break;
            case 9:
                cof cofVar = (cof) this.b;
                if (cofVar.V0 == animator) {
                    cofVar.V0 = null;
                    break;
                }
                break;
            case 10:
                aof aofVar = (aof) this.b;
                aofVar.n = false;
                aofVar.r = null;
                aofVar.c.setLayerType(0, null);
                break;
            case 11:
                iof iofVar = (iof) this.b;
                iofVar.R = 0.0f;
                iofVar.S = 0.0f;
                iofVar.f0 = null;
                break;
            case 12:
                hpf hpfVar = (hpf) this.b;
                hpfVar.M = null;
                hpfVar.m0 = 1.0f;
                hpfVar.l0 = 0.0f;
                hpfVar.k0 = 0.0f;
                hpfVar.b();
                break;
            case 13:
                xqf xqfVar = (xqf) this.b;
                EditTextBoldCursor editTextBoldCursor = xqfVar.b;
                if (xqfVar.s == animator) {
                    xqfVar.s = null;
                    xqfVar.a.setVisibility(xqfVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(xqfVar.H ? 0 : 4);
                    if (xqfVar.H && !xqfVar.I) {
                        editTextBoldCursor.requestFocus();
                        nm.J3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 14:
                mrf mrfVar = (mrf) this.b;
                mrfVar.n = null;
                mrfVar.d.setVisibility(mrfVar.x ? 4 : 0);
                mrfVar.f.setVisibility(mrfVar.y ? 0 : 4);
                break;
            case 15:
                ((awf) this.b).i0 = null;
                break;
            case 16:
                ((cxf) ((bw) this.b).b).c.setVisibility(4);
                break;
            case 17:
                ((k1g) this.b).O = null;
                break;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        switch (this.a) {
            case 7:
                klf klfVar = (klf) this.b;
                klfVar.e = klfVar.c;
                klfVar.f = klfVar.d;
                SecureRandom secureRandom = Utilities.b;
                klfVar.c = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                klfVar.d = nm.M(12.0f) + secureRandom.nextInt(nm.M(16.0f));
                ValueAnimator valueAnimator = klfVar.b;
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
