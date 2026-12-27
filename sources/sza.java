// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class sza extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sza(byte b, Object obj, boolean z) {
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
                ((s1b) obj).E1 = null;
                break;
            case 10:
                yee yeeVar = (yee) obj;
                AnimatorSet animatorSet = yeeVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    yeeVar.m1 = null;
                    break;
                }
                break;
            case 11:
                xge xgeVar = (xge) obj;
                AnimatorSet animatorSet2 = xgeVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    xgeVar.r1 = null;
                    break;
                }
                break;
            case 13:
                i2f i2fVar = (i2f) obj;
                AnimatorSet animatorSet3 = i2fVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i2fVar.f = null;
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
                s1b s1bVar = (s1b) obj;
                if (s1bVar.E1 != null) {
                    s1bVar.E1 = null;
                    if (!z) {
                        s1bVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                v1b v1bVar = (v1b) obj;
                ValueAnimator valueAnimator = v1bVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    v1bVar.F0 = z ? 1.0f : 0.0f;
                    v1bVar.E0 = null;
                    break;
                }
                break;
            case 2:
                itb itbVar = (itb) obj;
                if (z) {
                    itbVar.setVisibility(8);
                }
                itbVar.c = null;
                break;
            case 3:
                lvb lvbVar = (lvb) obj;
                if (!z) {
                    lvbVar.Z0.setVisibility(8);
                }
                lvbVar.j2 = null;
                break;
            case 4:
                ewb ewbVar = (ewb) obj;
                ewbVar.M0.e();
                ewbVar.i0 = z ? ewbVar.x.c : 0.0f;
                fn8 currentPeerView = ewbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ewbVar.w.invalidate();
                ewbVar.y1 = null;
                break;
            case 5:
                super.onAnimationEnd(animator);
                wud wudVar = (wud) obj;
                wudVar.Q = z ? 1.0f : 0.0f;
                wudVar.invalidate();
                break;
            case 6:
                ((nxd) obj).H = z ? 1.0f : 0.0f;
                break;
            case 7:
                m5e m5eVar = (m5e) obj;
                long j = m5eVar.f;
                if (m5eVar.h0 == animator) {
                    m5eVar.b0 = z ? 1.0f : 0.0f;
                    m5eVar.m();
                    m5eVar.c0 = false;
                    ImageView imageView = m5eVar.L;
                    boolean z2 = m5eVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = m5eVar.K;
                    if (!m5eVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    m5eVar.h0 = null;
                    kq7.w1(m5eVar.e).d4.edit().putBoolean(qz6.m(j, "topicssidetabs"), m5eVar.a0).putBoolean(qz6.m(j, "topicssidetabsb"), m5eVar.W).apply();
                    Boolean bool = m5eVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = m5eVar.g0.booleanValue();
                        m5eVar.g0 = null;
                        m5eVar.a(booleanValue);
                    }
                    an.h3(new oub(this, (byte) 27));
                    break;
                }
                break;
            case 8:
                h5e h5eVar = (h5e) obj;
                h5eVar.J = z ? 1.0f : 0.0f;
                h5eVar.h();
                break;
            case 9:
                l5e l5eVar = (l5e) obj;
                l5eVar.b0 = z ? 1.0f : 0.0f;
                l5eVar.h();
                l5eVar.g();
                break;
            case 10:
                yee yeeVar = (yee) obj;
                AnimatorSet animatorSet = yeeVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        yeeVar.n1.setVisibility(4);
                    }
                    yeeVar.m1 = null;
                    break;
                }
                break;
            case 11:
                xge xgeVar = (xge) obj;
                AnimatorSet animatorSet2 = xgeVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        xgeVar.q1.setVisibility(4);
                    }
                    xgeVar.r1 = null;
                    break;
                }
                break;
            case 12:
                ate ateVar = (ate) obj;
                ateVar.w = null;
                if (z) {
                    TextView[] textViewArr = ateVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!ateVar.K && (drawable = (drawableArr = ateVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                ateVar.K = false;
                if (!ateVar.S) {
                    ateVar.n = ateVar.r;
                }
                ateVar.s = 0.0f;
                ateVar.invalidate();
                break;
            case 13:
                i2f i2fVar = (i2f) obj;
                AnimatorSet animatorSet3 = i2fVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i2fVar.f = null;
                    if (!z) {
                        i2fVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 14:
                l4f l4fVar = (l4f) obj;
                ad adVar = l4fVar.c0;
                if (!l4fVar.a0) {
                    adVar.setVisibility(8);
                    adVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                l4fVar.b0 = f;
                adVar.setAlpha(f);
                l4fVar.invalidate();
                if (!l4fVar.a0) {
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
