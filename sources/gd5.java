// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public gd5(ix5 ix5Var, RectF rectF) {
        this.a = (byte) 7;
        this.b = ix5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 15:
                ((kj6) this.b).s = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ld5 ld5Var = ((hd5) obj).t0;
                if (ld5Var.x0.getParent() != null) {
                    ld5Var.a.removeView(ld5Var.x0);
                    break;
                }
                break;
            case 1:
                ae5 ae5Var = (ae5) obj;
                ae5Var.s = null;
                ae5Var.r = 1.0f;
                ae5Var.a();
                ae5Var.d();
                break;
            case 2:
                ((bg5) obj).H = null;
                break;
            case 3:
                lj5 lj5Var = (lj5) obj;
                lj5Var.A0 = 1.0f;
                lj5Var.invalidate();
                break;
            case 4:
                bt5 bt5Var = (bt5) obj;
                bt5Var.a.getPainting().c(null, bt5Var.a.getCurrentColor(), true, null);
                bt5Var.r = null;
                break;
            case 5:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    break;
                }
                break;
            case 6:
                iv5 iv5Var = (iv5) obj;
                iv5Var.a = null;
                iv5Var.b = false;
                break;
            case 7:
                ix5 ix5Var = (ix5) obj;
                ex5 ex5Var = ix5Var.C;
                if (ex5Var != null) {
                    ex5Var.setProgress(1.0f);
                    ix5Var.C.invalidate();
                }
                ix5Var.y(1.0f);
                ix5Var.x0 = null;
                break;
            case 8:
                rb2 rb2Var = (rb2) obj;
                ((ez5) rb2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) rb2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                break;
            case 9:
                qz5 qz5Var = (qz5) obj;
                if (!qz5Var.f) {
                    qz5Var.c.setVisibility(8);
                    break;
                }
                break;
            case 10:
                super.onAnimationEnd(animator);
                x16 x16Var = (x16) obj;
                ImageView imageView = x16Var.c;
                x16Var.c = x16Var.d;
                x16Var.d = imageView;
                imageView.bringToFront();
                x16Var.d.setVisibility(8);
                x16Var.h = null;
                break;
            case 11:
                ((t56) obj).h.setVisibility(8);
                break;
            case 12:
                yf4 yf4Var = (yf4) obj;
                FrameLayout frameLayout = yf4Var.b;
                m81 m81Var = (m81) yf4Var.c;
                if (m81Var.getParent() != null) {
                    frameLayout.removeView(m81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((fb) yf4Var.d);
                break;
            case 13:
                oc6 oc6Var = (oc6) obj;
                tc6 tc6Var = oc6Var.L;
                if (tc6Var != null && oc6Var.J == tc6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    oc6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new dh4((Object) this, (byte) 26));
                    oc6Var.K.setStartDelay(3000L);
                    oc6Var.K.setDuration(550L);
                    oc6Var.K.setInterpolator(new LinearInterpolator());
                    oc6Var.K.start();
                    break;
                }
                break;
            case 14:
                bg6 bg6Var = (bg6) obj;
                bg6Var.E = false;
                bg6Var.x0();
                break;
            case 15:
                kj6 kj6Var = (kj6) obj;
                if (kj6Var.s != null && kj6Var.n != null) {
                    kj6Var.r.setVisibility(4);
                    kj6Var.s = null;
                    break;
                }
                break;
            case 16:
                okc okcVar = ((MediaController) obj).j0;
                if (okcVar != null) {
                    okcVar.f0();
                    break;
                }
                break;
            case 17:
                try {
                    ((okc) obj).l0();
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 18:
                w87 w87Var = (w87) obj;
                w87Var.d0.h = null;
                w87Var.e(w87Var.T, w87Var.S);
                break;
            case 19:
                ((ja7) obj).U.setVisibility(8);
                break;
            case 20:
                ws7 ws7Var = (ws7) obj;
                ws7Var.f = 1.0f;
                ws7Var.invalidate();
                break;
            case 21:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    break;
                }
                break;
            case 22:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                break;
            case 23:
                xz7 xz7Var = (xz7) obj;
                if (animator == xz7Var.r) {
                    xz7Var.f = xz7Var.h;
                    xz7Var.h = -1;
                    xz7Var.r = null;
                    break;
                }
                break;
            case 24:
                super.onAnimationEnd(animator);
                j18 j18Var = (j18) obj;
                ImageView imageView2 = j18Var.c;
                j18Var.c = j18Var.d;
                j18Var.d = imageView2;
                imageView2.bringToFront();
                j18Var.d.setVisibility(8);
                j18Var.h = null;
                break;
            case 25:
                o38 o38Var = (o38) obj;
                o38Var.T = null;
                o38Var.r.setText("");
                j38 j38Var = o38Var.s;
                int i = j38.n;
                j38Var.b(false);
                o38Var.setVisibility(8);
                o38Var.b0 = 0.0f;
                o38Var.h(0.0f);
                o38Var.setAlpha(0.0f);
                o38Var.j();
                break;
            case 26:
                AnimatorSet animatorSet = (AnimatorSet) obj;
                if (animatorSet != null) {
                    animatorSet.start();
                    break;
                }
                break;
            case 27:
                j38 j38Var2 = (j38) ((qf0) obj).c;
                AnimatorSet animatorSet2 = (AnimatorSet) j38Var2.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j38Var2.e = null;
                    break;
                }
                break;
            case 28:
                q88 q88Var = (q88) obj;
                uh1 uh1Var = q88Var.Y;
                if (uh1Var != null) {
                    if (uh1Var.getParent() != null) {
                        ((ViewGroup) q88Var.Y.getParent()).removeView(q88Var.Y);
                    }
                    q88Var.Y = null;
                }
                q88Var.a0 = null;
                super.onAnimationEnd(animator);
                break;
            default:
                p98 p98Var = (p98) obj;
                xa8 xa8Var = p98Var.c8;
                xa8Var.invalidate();
                p98Var.setAnimatedTop(0);
                xa8Var.L2 = true;
                View view = p98Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    p98Var.v2.setTranslationY(((1.0f - p98Var.getTopViewEnterProgress()) * p98Var.v2.getLayoutParams().height) + p98Var.I2);
                }
                xa8Var.U1 = null;
                break;
        }
    }

    public /* synthetic */ gd5(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
