// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class tya extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ tya(byte b, Object obj, boolean z) {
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
                ((t0b) obj).E1 = null;
                break;
            case 10:
                mde mdeVar = (mde) obj;
                AnimatorSet animatorSet = mdeVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mdeVar.m1 = null;
                    break;
                }
                break;
            case 11:
                lfe lfeVar = (lfe) obj;
                AnimatorSet animatorSet2 = lfeVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    lfeVar.r1 = null;
                    break;
                }
                break;
            case 13:
                t0f t0fVar = (t0f) obj;
                AnimatorSet animatorSet3 = t0fVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    t0fVar.f = null;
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
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t0b t0bVar = (t0b) obj;
                if (t0bVar.E1 != null) {
                    t0bVar.E1 = null;
                    if (!z) {
                        t0bVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                w0b w0bVar = (w0b) obj;
                ValueAnimator valueAnimator = w0bVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    w0bVar.F0 = z ? 1.0f : 0.0f;
                    w0bVar.E0 = null;
                    break;
                }
                break;
            case 2:
                jsb jsbVar = (jsb) obj;
                if (z) {
                    jsbVar.setVisibility(8);
                }
                jsbVar.c = null;
                break;
            case 3:
                nub nubVar = (nub) obj;
                if (!z) {
                    nubVar.Z0.setVisibility(8);
                }
                nubVar.j2 = null;
                break;
            case 4:
                gvb gvbVar = (gvb) obj;
                gvbVar.M0.e();
                gvbVar.i0 = z ? gvbVar.x.c : 0.0f;
                fm8 currentPeerView = gvbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                gvbVar.w.invalidate();
                gvbVar.y1 = null;
                break;
            case 5:
                super.onAnimationEnd(animator);
                mtd mtdVar = (mtd) obj;
                mtdVar.Q = z ? 1.0f : 0.0f;
                mtdVar.invalidate();
                break;
            case 6:
                ((bwd) obj).H = z ? 1.0f : 0.0f;
                break;
            case 7:
                z3e z3eVar = (z3e) obj;
                long j = z3eVar.f;
                if (z3eVar.h0 == animator) {
                    z3eVar.b0 = z ? 1.0f : 0.0f;
                    z3eVar.m();
                    z3eVar.c0 = false;
                    ImageView imageView = z3eVar.L;
                    boolean z2 = z3eVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = z3eVar.K;
                    if (!z3eVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    z3eVar.h0 = null;
                    wp7.w1(z3eVar.e).d4.edit().putBoolean(cz6.m(j, "topicssidetabs"), z3eVar.a0).putBoolean(cz6.m(j, "topicssidetabsb"), z3eVar.W).apply();
                    Boolean bool = z3eVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = z3eVar.g0.booleanValue();
                        z3eVar.g0 = null;
                        z3eVar.a(booleanValue);
                    }
                    an.h3(new ptb(this, (byte) 27));
                    break;
                }
                break;
            case 8:
                u3e u3eVar = (u3e) obj;
                u3eVar.J = z ? 1.0f : 0.0f;
                u3eVar.h();
                break;
            case 9:
                y3e y3eVar = (y3e) obj;
                y3eVar.b0 = z ? 1.0f : 0.0f;
                y3eVar.h();
                y3eVar.g();
                break;
            case 10:
                mde mdeVar = (mde) obj;
                AnimatorSet animatorSet = mdeVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        mdeVar.n1.setVisibility(4);
                    }
                    mdeVar.m1 = null;
                    break;
                }
                break;
            case 11:
                lfe lfeVar = (lfe) obj;
                AnimatorSet animatorSet2 = lfeVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        lfeVar.q1.setVisibility(4);
                    }
                    lfeVar.r1 = null;
                    break;
                }
                break;
            case 12:
                lre lreVar = (lre) obj;
                lreVar.w = null;
                if (z) {
                    TextView[] textViewArr = lreVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!lreVar.K && (drawable = (drawableArr = lreVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                lreVar.K = false;
                if (!lreVar.S) {
                    lreVar.n = lreVar.r;
                }
                lreVar.s = 0.0f;
                lreVar.invalidate();
                break;
            case 13:
                t0f t0fVar = (t0f) obj;
                AnimatorSet animatorSet3 = t0fVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    t0fVar.f = null;
                    if (!z) {
                        t0fVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 14:
                v2f v2fVar = (v2f) obj;
                ad adVar = v2fVar.c0;
                if (!v2fVar.a0) {
                    adVar.setVisibility(8);
                    adVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                v2fVar.b0 = f;
                adVar.setAlpha(f);
                v2fVar.invalidate();
                if (!v2fVar.a0) {
                    adVar.clearFocus();
                    an.x1(adVar);
                    break;
                } else {
                    adVar.requestFocus();
                    an.J3(adVar);
                    break;
                }
            default:
                tv tvVar = (tv) obj;
                ad adVar2 = tvVar.f0;
                if (!tvVar.d0) {
                    adVar2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                tvVar.e0 = f;
                adVar2.setAlpha(f);
                tvVar.j(tvVar.e0);
                tvVar.V.setTranslationX(an.M(56.0f) * tvVar.e0);
                tvVar.S.setTranslationX(an.M(112.0f) * tvVar.e0);
                tvVar.invalidate();
                break;
        }
    }
}
