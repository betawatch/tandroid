// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class bpa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bpa(Object obj, boolean z, byte b) {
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
                ((uqa) obj).E1 = null;
                break;
            case 10:
                o5f o5fVar = (o5f) obj;
                AnimatorSet animatorSet = o5fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    o5fVar.m1 = null;
                    break;
                }
                break;
            case 11:
                k7f k7fVar = (k7f) obj;
                AnimatorSet animatorSet2 = k7fVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k7fVar.r1 = null;
                    break;
                }
                break;
            case 13:
                tsf tsfVar = (tsf) obj;
                AnimatorSet animatorSet3 = tsfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tsfVar.f = null;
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
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        byte b2 = 0;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                uqa uqaVar = (uqa) obj;
                if (uqaVar.E1 != null) {
                    uqaVar.E1 = null;
                    if (!z) {
                        uqaVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                xqa xqaVar = (xqa) obj;
                ValueAnimator valueAnimator = xqaVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    xqaVar.F0 = z ? 1.0f : 0.0f;
                    xqaVar.E0 = null;
                    break;
                }
                break;
            case 2:
                vhb vhbVar = (vhb) obj;
                if (z) {
                    vhbVar.setVisibility(8);
                }
                vhbVar.c = null;
                break;
            case 3:
                xjb xjbVar = (xjb) obj;
                if (!z) {
                    xjbVar.Z0.setVisibility(8);
                }
                xjbVar.j2 = null;
                break;
            case 4:
                qkb qkbVar = (qkb) obj;
                qkbVar.M0.e();
                qkbVar.i0 = z ? qkbVar.x.c : 0.0f;
                bf8 currentPeerView = qkbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                qkbVar.w.invalidate();
                qkbVar.y1 = null;
                break;
            case 5:
                super.onAnimationEnd(animator);
                bme bmeVar = (bme) obj;
                bmeVar.Q = z ? 1.0f : 0.0f;
                bmeVar.invalidate();
                break;
            case 6:
                ((ooe) obj).H = z ? 1.0f : 0.0f;
                break;
            case 7:
                nwe nweVar = (nwe) obj;
                long j = nweVar.f;
                if (nweVar.h0 == animator) {
                    nweVar.b0 = z ? 1.0f : 0.0f;
                    nweVar.m();
                    nweVar.c0 = false;
                    ImageView imageView = nweVar.L;
                    boolean z2 = nweVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = nweVar.K;
                    if (!nweVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    nweVar.h0 = null;
                    gj7.w1(nweVar.e).d4.edit().putBoolean(ss6.n(j, "topicssidetabs"), nweVar.a0).putBoolean(ss6.n(j, "topicssidetabsb"), nweVar.W).apply();
                    Boolean bool = nweVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = nweVar.g0.booleanValue();
                        nweVar.g0 = null;
                        nweVar.a(booleanValue);
                    }
                    nm.h3(new dwe(this, b2));
                    break;
                }
                break;
            case 8:
                iwe iweVar = (iwe) obj;
                iweVar.J = z ? 1.0f : 0.0f;
                iweVar.h();
                break;
            case 9:
                mwe mweVar = (mwe) obj;
                mweVar.b0 = z ? 1.0f : 0.0f;
                mweVar.h();
                mweVar.g();
                break;
            case 10:
                o5f o5fVar = (o5f) obj;
                AnimatorSet animatorSet = o5fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        o5fVar.n1.setVisibility(4);
                    }
                    o5fVar.m1 = null;
                    break;
                }
                break;
            case 11:
                k7f k7fVar = (k7f) obj;
                AnimatorSet animatorSet2 = k7fVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        k7fVar.q1.setVisibility(4);
                    }
                    k7fVar.r1 = null;
                    break;
                }
                break;
            case 12:
                mjf mjfVar = (mjf) obj;
                mjfVar.w = null;
                if (z) {
                    TextView[] textViewArr = mjfVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!mjfVar.K && (drawable = (drawableArr = mjfVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                mjfVar.K = false;
                if (!mjfVar.S) {
                    mjfVar.n = mjfVar.r;
                }
                mjfVar.s = 0.0f;
                mjfVar.invalidate();
                break;
            case 13:
                tsf tsfVar = (tsf) obj;
                AnimatorSet animatorSet3 = tsfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    tsfVar.f = null;
                    if (!z) {
                        tsfVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 14:
                uuf uufVar = (uuf) obj;
                wc wcVar = uufVar.c0;
                if (!uufVar.a0) {
                    wcVar.setVisibility(8);
                    wcVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                uufVar.b0 = f;
                wcVar.setAlpha(f);
                uufVar.invalidate();
                if (!uufVar.a0) {
                    wcVar.clearFocus();
                    nm.x1(wcVar);
                    break;
                } else {
                    wcVar.requestFocus();
                    nm.J3(wcVar);
                    break;
                }
            default:
                fv fvVar = (fv) obj;
                wc wcVar2 = fvVar.f0;
                if (!fvVar.d0) {
                    wcVar2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                fvVar.e0 = f;
                wcVar2.setAlpha(f);
                fvVar.j(fvVar.e0);
                fvVar.V.setTranslationX(nm.M(56.0f) * fvVar.e0);
                fvVar.S.setTranslationX(nm.M(112.0f) * fvVar.e0);
                fvVar.invalidate();
                break;
        }
    }
}
