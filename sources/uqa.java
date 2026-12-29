// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uqa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uqa(Object obj, boolean z, byte b) {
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
                ((nsa) obj).E1 = null;
                break;
            case 10:
                g9f g9fVar = (g9f) obj;
                AnimatorSet animatorSet = g9fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g9fVar.m1 = null;
                    break;
                }
                break;
            case 11:
                cbf cbfVar = (cbf) obj;
                AnimatorSet animatorSet2 = cbfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    cbfVar.r1 = null;
                    break;
                }
                break;
            case 13:
                nwf nwfVar = (nwf) obj;
                AnimatorSet animatorSet3 = nwfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nwfVar.f = null;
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
                nsa nsaVar = (nsa) obj;
                if (nsaVar.E1 != null) {
                    nsaVar.E1 = null;
                    if (!z) {
                        nsaVar.s0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                qsa qsaVar = (qsa) obj;
                ValueAnimator valueAnimator = qsaVar.E0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    qsaVar.F0 = z ? 1.0f : 0.0f;
                    qsaVar.E0 = null;
                    break;
                }
                break;
            case 2:
                qjb qjbVar = (qjb) obj;
                if (z) {
                    qjbVar.setVisibility(8);
                }
                qjbVar.c = null;
                break;
            case 3:
                rlb rlbVar = (rlb) obj;
                if (!z) {
                    rlbVar.Z0.setVisibility(8);
                }
                rlbVar.j2 = null;
                break;
            case 4:
                lmb lmbVar = (lmb) obj;
                lmbVar.M0.e();
                lmbVar.i0 = z ? lmbVar.x.c : 0.0f;
                tg8 currentPeerView = lmbVar.r0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                lmbVar.w.invalidate();
                lmbVar.y1 = null;
                break;
            case 5:
                super.onAnimationEnd(animator);
                zoe zoeVar = (zoe) obj;
                zoeVar.Q = z ? 1.0f : 0.0f;
                zoeVar.invalidate();
                break;
            case 6:
                ((pre) obj).H = z ? 1.0f : 0.0f;
                break;
            case 7:
                rze rzeVar = (rze) obj;
                long j = rzeVar.f;
                if (rzeVar.h0 == animator) {
                    rzeVar.b0 = z ? 1.0f : 0.0f;
                    rzeVar.m();
                    rzeVar.c0 = false;
                    ImageView imageView = rzeVar.L;
                    boolean z2 = rzeVar.W;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = rzeVar.K;
                    if (!rzeVar.W) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    rzeVar.h0 = null;
                    mk7.w1(rzeVar.e).d4.edit().putBoolean(zt6.n(j, "topicssidetabs"), rzeVar.a0).putBoolean(zt6.n(j, "topicssidetabsb"), rzeVar.W).apply();
                    Boolean bool = rzeVar.g0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = rzeVar.g0.booleanValue();
                        rzeVar.g0 = null;
                        rzeVar.a(booleanValue);
                    }
                    nm.h3(new axe(this, (byte) 2));
                    break;
                }
                break;
            case 8:
                mze mzeVar = (mze) obj;
                mzeVar.J = z ? 1.0f : 0.0f;
                mzeVar.h();
                break;
            case 9:
                qze qzeVar = (qze) obj;
                qzeVar.b0 = z ? 1.0f : 0.0f;
                qzeVar.h();
                qzeVar.g();
                break;
            case 10:
                g9f g9fVar = (g9f) obj;
                AnimatorSet animatorSet = g9fVar.m1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        g9fVar.n1.setVisibility(4);
                    }
                    g9fVar.m1 = null;
                    break;
                }
                break;
            case 11:
                cbf cbfVar = (cbf) obj;
                AnimatorSet animatorSet2 = cbfVar.r1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        cbfVar.q1.setVisibility(4);
                    }
                    cbfVar.r1 = null;
                    break;
                }
                break;
            case 12:
                hnf hnfVar = (hnf) obj;
                hnfVar.w = null;
                if (z) {
                    TextView[] textViewArr = hnfVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!hnfVar.K && (drawable = (drawableArr = hnfVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                hnfVar.K = false;
                if (!hnfVar.S) {
                    hnfVar.n = hnfVar.r;
                }
                hnfVar.s = 0.0f;
                hnfVar.invalidate();
                break;
            case 13:
                nwf nwfVar = (nwf) obj;
                AnimatorSet animatorSet3 = nwfVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nwfVar.f = null;
                    if (!z) {
                        nwfVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 14:
                ryf ryfVar = (ryf) obj;
                wc wcVar = ryfVar.c0;
                if (!ryfVar.a0) {
                    wcVar.setVisibility(8);
                    wcVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                ryfVar.b0 = f;
                wcVar.setAlpha(f);
                ryfVar.invalidate();
                if (!ryfVar.a0) {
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
