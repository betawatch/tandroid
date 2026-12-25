// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kta extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kta(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((rta) obj).n = null;
                break;
            case 1:
                ((a1b) obj).E1 = null;
                break;
            case 11:
                kuc kucVar = (kuc) obj;
                AnimatorSet animatorSet = kucVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    kucVar.m1 = null;
                    break;
                }
                break;
            case 12:
                jwc jwcVar = (jwc) obj;
                AnimatorSet animatorSet2 = jwcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jwcVar.r1 = null;
                    break;
                }
                break;
            case 14:
                rhd rhdVar = (rhd) obj;
                AnimatorSet animatorSet3 = rhdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rhdVar.f = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        eo5 eo5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                rta rtaVar = (rta) obj;
                if (rtaVar.n != null && (eo5Var = rtaVar.r) != null) {
                    if (!z) {
                        eo5Var.setVisibility(4);
                    }
                    rtaVar.n = null;
                    break;
                }
                break;
            case 1:
                a1b a1bVar = (a1b) obj;
                if (a1bVar.E1 != null) {
                    a1bVar.E1 = null;
                    if (!z) {
                        a1bVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 2:
                d1b d1bVar = (d1b) obj;
                ValueAnimator valueAnimator = d1bVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    d1bVar.F0 = z ? 1.0f : 0.0f;
                    d1bVar.E0 = null;
                    break;
                }
                break;
            case 3:
                qsb qsbVar = (qsb) obj;
                if (z) {
                    qsbVar.setVisibility(8);
                }
                qsbVar.c = null;
                break;
            case 4:
                uub uubVar = (uub) obj;
                if (!z) {
                    uubVar.Z0.setVisibility(8);
                }
                uubVar.j2 = null;
                break;
            case 5:
                nvb nvbVar = (nvb) obj;
                nvbVar.M0.e();
                nvbVar.i0 = z ? nvbVar.x.c : 0.0f;
                jm8 currentPeerView = nvbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                nvbVar.w.invalidate();
                nvbVar.y1 = null;
                break;
            case 6:
                super.onAnimationEnd(animator);
                jac jacVar = (jac) obj;
                jacVar.Q = z ? 1.0f : 0.0f;
                jacVar.invalidate();
                break;
            case 7:
                ((adc) obj).H = z ? 1.0f : 0.0f;
                break;
            case 8:
                ykc ykcVar = (ykc) obj;
                long j = ykcVar.f;
                if (ykcVar.h0 == animator) {
                    ykcVar.b0 = z ? 1.0f : 0.0f;
                    ykcVar.m();
                    ykcVar.c0 = false;
                    ImageView imageView = ykcVar.L;
                    boolean z2 = ykcVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = ykcVar.K;
                    if (!ykcVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    ykcVar.h0 = null;
                    cq7.w1(ykcVar.e).d4.edit().putBoolean(jz6.m(j, "topicssidetabs"), ykcVar.a0).putBoolean(jz6.m(j, "topicssidetabsb"), ykcVar.W).apply();
                    Boolean bool = ykcVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = ykcVar.g0.booleanValue();
                        ykcVar.g0 = null;
                        ykcVar.a(booleanValue);
                    }
                    cn.g3(new tsb(this, (byte) 29));
                    break;
                }
                break;
            case 9:
                tkc tkcVar = (tkc) obj;
                tkcVar.J = z ? 1.0f : 0.0f;
                tkcVar.h();
                break;
            case 10:
                xkc xkcVar = (xkc) obj;
                xkcVar.b0 = z ? 1.0f : 0.0f;
                xkcVar.h();
                xkcVar.g();
                break;
            case 11:
                kuc kucVar = (kuc) obj;
                AnimatorSet animatorSet = kucVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        kucVar.n1.setVisibility(4);
                    }
                    kucVar.m1 = null;
                    break;
                }
                break;
            case 12:
                jwc jwcVar = (jwc) obj;
                AnimatorSet animatorSet2 = jwcVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jwcVar.q1.setVisibility(4);
                    }
                    jwcVar.r1 = null;
                    break;
                }
                break;
            case 13:
                i8d i8dVar = (i8d) obj;
                i8dVar.w = null;
                if (z) {
                    TextView[] textViewArr = i8dVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!i8dVar.K && (drawable = (drawableArr = i8dVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                i8dVar.K = false;
                if (!i8dVar.S) {
                    i8dVar.n = i8dVar.r;
                }
                i8dVar.s = 0.0f;
                i8dVar.invalidate();
                break;
            case 14:
                rhd rhdVar = (rhd) obj;
                AnimatorSet animatorSet3 = rhdVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    rhdVar.f = null;
                    if (!z) {
                        rhdVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 15:
                ujd ujdVar = (ujd) obj;
                ad adVar = ujdVar.c0;
                if (!ujdVar.a0) {
                    adVar.setVisibility(8);
                    adVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                ujdVar.b0 = f;
                adVar.setAlpha(f);
                ujdVar.invalidate();
                if (!ujdVar.a0) {
                    adVar.clearFocus();
                    cn.x1(adVar);
                    break;
                } else {
                    adVar.requestFocus();
                    cn.I3(adVar);
                    break;
                }
            default:
                vv vvVar = (vv) obj;
                ad adVar2 = vvVar.f0;
                if (!vvVar.d0) {
                    adVar2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                vvVar.e0 = f;
                adVar2.setAlpha(f);
                vvVar.j(vvVar.e0);
                vvVar.V.setTranslationX(cn.M(56.0f) * vvVar.e0);
                vvVar.S.setTranslationX(cn.M(112.0f) * vvVar.e0);
                vvVar.invalidate();
                break;
        }
    }
}
