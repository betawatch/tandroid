// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.r;
import org.telegram.ui.NotificationsCustomSettingsActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qx4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public qx4(t06 t06Var, RectF rectF) {
        this.a = (byte) 14;
        this.b = t06Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 22:
                ((ym6) this.b).s = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.b;
        switch (b) {
            case 0:
                by4 by4Var = (by4) ((ln0) obj).c;
                by4Var.G.setVisibility(8);
                by4Var.d.setVisibility(8);
                break;
            case 1:
                r05 r05Var = (r05) obj;
                if (r05Var.w == animator) {
                    r05Var.w = null;
                    break;
                }
                break;
            case 2:
                j15 j15Var = (j15) obj;
                if (j15Var.F == animator) {
                    j15Var.F = null;
                    if (!j15Var.E) {
                        j15Var.w.setVisibility(8);
                        break;
                    }
                }
                break;
            case 3:
                ((y15) obj).b.r1.setVisibility(8);
                break;
            case 4:
                gc5 gc5Var = (gc5) obj;
                if (gc5Var.k == animator) {
                    gc5Var.k = null;
                    if (gc5Var.e == 2) {
                        gc5Var.d();
                        break;
                    }
                }
                break;
            case 5:
                vf5 vf5Var = ((ze5) obj).p;
                vf5 vf5Var2 = vf5.o5;
                vf5Var.M0();
                vf5Var.b.invalidate();
                vf5Var.F1.invalidate();
                if (vf5Var.h2) {
                    vf5Var.h2 = false;
                    vf5Var.y0(true);
                    break;
                }
                break;
            case 6:
                super.onAnimationEnd(animator);
                lf5 lf5Var = (lf5) obj;
                lf5Var.G = null;
                vf5 vf5Var3 = lf5Var.L;
                vf5Var3.F1.invalidate();
                vf5Var3.P3.invalidate();
                vf5Var3.b.invalidate();
                vf5Var3.A1();
                lf5Var.H.clear();
                lf5Var.I.clear();
                break;
            case 7:
                wg5 wg5Var = ((sg5) obj).t0;
                if (wg5Var.x0.getParent() != null) {
                    wg5Var.a.removeView(wg5Var.x0);
                    break;
                }
                break;
            case 8:
                kh5 kh5Var = (kh5) obj;
                kh5Var.s = null;
                kh5Var.r = 1.0f;
                kh5Var.a();
                kh5Var.d();
                break;
            case 9:
                ((kj5) obj).H = null;
                break;
            case 10:
                vm5 vm5Var = (vm5) obj;
                vm5Var.A0 = 1.0f;
                vm5Var.invalidate();
                break;
            case 11:
                lw5 lw5Var = (lw5) obj;
                lw5Var.a.getPainting().c(null, lw5Var.a.getCurrentColor(), true, null);
                lw5Var.r = null;
                break;
            case 12:
                r rVar = (r) obj;
                if (animator == rVar.c0) {
                    rVar.m();
                    rVar.setVisibility(4);
                    break;
                }
                break;
            case 13:
                sy5 sy5Var = (sy5) obj;
                sy5Var.a = null;
                sy5Var.b = false;
                break;
            case 14:
                t06 t06Var = (t06) obj;
                p06 p06Var = t06Var.E;
                if (p06Var != null) {
                    p06Var.setProgress(1.0f);
                    t06Var.E.invalidate();
                }
                t06Var.y(1.0f);
                t06Var.F0 = null;
                break;
            case 15:
                rc2 rc2Var = (rc2) obj;
                ((o26) rc2Var.e).w1 = false;
                TextView[] textViewArr = (TextView[]) rc2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                break;
            case 16:
                a36 a36Var = (a36) obj;
                if (!a36Var.f) {
                    a36Var.c.setVisibility(8);
                    break;
                }
                break;
            case 17:
                super.onAnimationEnd(animator);
                i56 i56Var = (i56) obj;
                ImageView imageView = i56Var.c;
                i56Var.c = i56Var.d;
                i56Var.d = imageView;
                imageView.bringToFront();
                i56Var.d.setVisibility(8);
                i56Var.h = null;
                break;
            case 18:
                ((g96) obj).h.setVisibility(8);
                break;
            case 19:
                ai4 ai4Var = (ai4) obj;
                FrameLayout frameLayout = ai4Var.b;
                n91 n91Var = (n91) ai4Var.c;
                if (n91Var.getParent() != null) {
                    frameLayout.removeView(n91Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) ai4Var.d);
                break;
            case 20:
                bg6 bg6Var = (bg6) obj;
                gg6 gg6Var = bg6Var.L;
                if (gg6Var != null && bg6Var.J == gg6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    bg6Var.K = ofFloat;
                    ofFloat.addUpdateListener(new tf6(this, b2));
                    bg6Var.K.setStartDelay(3000L);
                    bg6Var.K.setDuration(550L);
                    bg6Var.K.setInterpolator(new LinearInterpolator());
                    bg6Var.K.start();
                    break;
                }
                break;
            case 21:
                oj6 oj6Var = (oj6) obj;
                oj6Var.E = false;
                oj6Var.z0();
                break;
            case 22:
                ym6 ym6Var = (ym6) obj;
                if (ym6Var.s != null && ym6Var.n != null) {
                    ym6Var.r.setVisibility(4);
                    ym6Var.s = null;
                    break;
                }
                break;
            case 23:
                vpc vpcVar = ((MediaController) obj).j0;
                if (vpcVar != null) {
                    vpcVar.f0();
                    break;
                }
                break;
            case 24:
                try {
                    ((vpc) obj).l0();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 25:
                xb7 xb7Var = (xb7) obj;
                xb7Var.d0.h = null;
                xb7Var.e(xb7Var.T, xb7Var.S);
                break;
            case 26:
                ((md7) obj).U.setVisibility(8);
                break;
            case 27:
                ax7 ax7Var = (ax7) obj;
                ax7Var.f = 1.0f;
                ax7Var.invalidate();
                break;
            case 28:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) obj;
                if (animator.equals(notificationsCustomSettingsActivity.e)) {
                    notificationsCustomSettingsActivity.e = null;
                    break;
                }
                break;
            default:
                NumberTextView numberTextView = (NumberTextView) obj;
                numberTextView.d = null;
                numberTextView.b.clear();
                break;
        }
    }

    public /* synthetic */ qx4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
