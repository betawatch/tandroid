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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class io4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public io4(w66 w66Var, RectF rectF) {
        this.a = (byte) 16;
        this.b = w66Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 24:
                ((ht6) this.b).s = null;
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
                ((po4) obj).a();
                break;
            case 1:
                cw4 cw4Var = (cw4) obj;
                cw4Var.w = 1.0f;
                cw4Var.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                j25 j25Var = ((e25) obj).b;
                j25Var.b.d = 0.0f;
                j25Var.h0 = null;
                j25Var.j(j25Var.P);
                break;
            case 3:
                b35 b35Var = (b35) ((yo0) obj).c;
                b35Var.J.setVisibility(8);
                b35Var.d.setVisibility(8);
                break;
            case 4:
                u55 u55Var = (u55) obj;
                if (u55Var.w == animator) {
                    u55Var.w = null;
                    break;
                }
                break;
            case 5:
                m65 m65Var = (m65) obj;
                if (m65Var.F == animator) {
                    m65Var.F = null;
                    if (!m65Var.E) {
                        m65Var.w.setVisibility(8);
                        break;
                    }
                }
                break;
            case 6:
                ((c75) obj).b.v1.setVisibility(8);
                break;
            case 7:
                vh5 vh5Var = (vh5) obj;
                if (vh5Var.k == animator) {
                    vh5Var.k = null;
                    if (vh5Var.e == 2) {
                        vh5Var.e();
                        break;
                    }
                }
                break;
            case 8:
                nl5 nl5Var = ((rk5) obj).p;
                nl5 nl5Var2 = nl5.r5;
                nl5Var.N0();
                nl5Var.b.invalidate();
                nl5Var.I1.invalidate();
                if (nl5Var.k2) {
                    nl5Var.k2 = false;
                    nl5Var.z0(true);
                    break;
                }
                break;
            case 9:
                super.onAnimationEnd(animator);
                dl5 dl5Var = (dl5) obj;
                dl5Var.G = null;
                nl5 nl5Var3 = dl5Var.L;
                nl5Var3.I1.invalidate();
                nl5Var3.S3.invalidate();
                nl5Var3.b.invalidate();
                nl5Var3.B1();
                dl5Var.H.clear();
                dl5Var.I.clear();
                break;
            case 10:
                nm5 nm5Var = ((jm5) obj).w0;
                if (nm5Var.A0.getParent() != null) {
                    nm5Var.a.removeView(nm5Var.A0);
                    break;
                }
                break;
            case 11:
                bn5 bn5Var = (bn5) obj;
                bn5Var.s = null;
                bn5Var.r = 1.0f;
                bn5Var.a();
                bn5Var.d();
                break;
            case 12:
                ((bp5) obj).K = null;
                break;
            case 13:
                ls5 ls5Var = (ls5) obj;
                ls5Var.D0 = 1.0f;
                ls5Var.invalidate();
                break;
            case 14:
                f26 f26Var = (f26) obj;
                f26Var.a.getPainting().c(null, f26Var.a.getCurrentColor(), true, null);
                f26Var.r = null;
                break;
            case 15:
                v46 v46Var = (v46) obj;
                v46Var.a = null;
                v46Var.b = false;
                break;
            case 16:
                w66 w66Var = (w66) obj;
                s66 s66Var = w66Var.E;
                if (s66Var != null) {
                    s66Var.setProgress(1.0f);
                    w66Var.E.invalidate();
                }
                w66Var.y(1.0f);
                w66Var.F0 = null;
                break;
            case 17:
                me2 me2Var = (me2) obj;
                ((t86) me2Var.e).z1 = false;
                TextView[] textViewArr = (TextView[]) me2Var.b;
                TextView textView = textViewArr[0];
                textViewArr[0] = textViewArr[1];
                textViewArr[1] = textView;
                break;
            case 18:
                f96 f96Var = (f96) obj;
                if (!f96Var.f) {
                    f96Var.c.setVisibility(8);
                    break;
                }
                break;
            case 19:
                super.onAnimationEnd(animator);
                nb6 nb6Var = (nb6) obj;
                ImageView imageView = nb6Var.c;
                nb6Var.c = nb6Var.d;
                nb6Var.d = imageView;
                imageView.bringToFront();
                nb6Var.d.setVisibility(8);
                nb6Var.h = null;
                break;
            case 20:
                ((lf6) obj).h.setVisibility(8);
                break;
            case 21:
                lm4 lm4Var = (lm4) obj;
                FrameLayout frameLayout = lm4Var.b;
                xa1 xa1Var = (xa1) lm4Var.c;
                if (xa1Var.getParent() != null) {
                    frameLayout.removeView(xa1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) lm4Var.d);
                break;
            case 22:
                hm6 hm6Var = (hm6) obj;
                mm6 mm6Var = hm6Var.O;
                if (mm6Var != null && hm6Var.M == mm6Var.a) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    hm6Var.N = ofFloat;
                    ofFloat.addUpdateListener(new jg6(this, (byte) 5));
                    hm6Var.N.setStartDelay(3000L);
                    hm6Var.N.setDuration(550L);
                    hm6Var.N.setInterpolator(new LinearInterpolator());
                    hm6Var.N.start();
                    break;
                }
                break;
            case 23:
                vp6 vp6Var = (vp6) obj;
                vp6Var.H = false;
                vp6Var.G0();
                break;
            case 24:
                ht6 ht6Var = (ht6) obj;
                if (ht6Var.s != null && ht6Var.n != null) {
                    ht6Var.r.setVisibility(4);
                    ht6Var.s = null;
                    break;
                }
                break;
            case 25:
                cke ckeVar = ((MediaController) obj).m0;
                if (ckeVar != null) {
                    ckeVar.f0();
                    break;
                }
                break;
            case 26:
                try {
                    ((cke) obj).l0();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 27:
                di7 di7Var = (di7) obj;
                di7Var.g0.h = null;
                di7Var.e(di7Var.W, di7Var.V);
                break;
            case 28:
                ((sj7) obj).X.setVisibility(8);
                break;
            default:
                y38 y38Var = (y38) obj;
                y38Var.f = 1.0f;
                y38Var.invalidate();
                break;
        }
    }

    public /* synthetic */ io4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
