// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uma extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uma(byte b, Object obj, boolean z) {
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
                ((bna) obj).n = null;
                break;
            case 1:
                ((kua) obj).B1 = null;
                break;
            case 11:
                lnc lncVar = (lnc) obj;
                AnimatorSet animatorSet = lncVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    lncVar.j1 = null;
                    break;
                }
                break;
            case 12:
                jpc jpcVar = (jpc) obj;
                AnimatorSet animatorSet2 = jpcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jpcVar.o1 = null;
                    break;
                }
                break;
            case 14:
                l9d l9dVar = (l9d) obj;
                AnimatorSet animatorSet3 = l9dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l9dVar.f = null;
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
        ti5 ti5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                bna bnaVar = (bna) obj;
                if (bnaVar.n != null && (ti5Var = bnaVar.r) != null) {
                    if (!z) {
                        ti5Var.setVisibility(4);
                    }
                    bnaVar.n = null;
                    break;
                }
                break;
            case 1:
                kua kuaVar = (kua) obj;
                if (kuaVar.B1 != null) {
                    kuaVar.B1 = null;
                    if (!z) {
                        kuaVar.p0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 2:
                nua nuaVar = (nua) obj;
                ValueAnimator valueAnimator = nuaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    nuaVar.C0 = z ? 1.0f : 0.0f;
                    nuaVar.B0 = null;
                    break;
                }
                break;
            case 3:
                tlb tlbVar = (tlb) obj;
                if (z) {
                    tlbVar.setVisibility(8);
                }
                tlbVar.c = null;
                break;
            case 4:
                xnb xnbVar = (xnb) obj;
                if (!z) {
                    xnbVar.W0.setVisibility(8);
                }
                xnbVar.g2 = null;
                break;
            case 5:
                qob qobVar = (qob) obj;
                qobVar.J0.e();
                qobVar.f0 = z ? qobVar.x.c : 0.0f;
                vg8 currentPeerView = qobVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                qobVar.w.invalidate();
                qobVar.v1 = null;
                break;
            case 6:
                super.onAnimationEnd(animator);
                v3c v3cVar = (v3c) obj;
                v3cVar.N = z ? 1.0f : 0.0f;
                v3cVar.invalidate();
                break;
            case 7:
                ((m6c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 8:
                kec kecVar = (kec) obj;
                long j = kecVar.f;
                if (kecVar.e0 == animator) {
                    kecVar.V = z ? 1.0f : 0.0f;
                    kecVar.m();
                    kecVar.W = false;
                    ImageView imageView = kecVar.I;
                    boolean z2 = kecVar.T;
                    int i = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = kecVar.H;
                    if (!kecVar.T) {
                        i = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i);
                    kecVar.e0 = null;
                    pk7.u1(kecVar.e).a4.edit().putBoolean(j47.n(j, "topicssidetabs"), kecVar.U).putBoolean(j47.n(j, "topicssidetabsb"), kecVar.T).apply();
                    Boolean bool = kecVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = kecVar.d0.booleanValue();
                        kecVar.d0 = null;
                        kecVar.a(booleanValue);
                    }
                    bm.g3(new eyb(this, (byte) 16));
                    break;
                }
                break;
            case 9:
                fec fecVar = (fec) obj;
                fecVar.G = z ? 1.0f : 0.0f;
                fecVar.h();
                break;
            case 10:
                jec jecVar = (jec) obj;
                jecVar.V = z ? 1.0f : 0.0f;
                jecVar.h();
                jecVar.g();
                break;
            case 11:
                lnc lncVar = (lnc) obj;
                AnimatorSet animatorSet = lncVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        lncVar.k1.setVisibility(4);
                    }
                    lncVar.j1 = null;
                    break;
                }
                break;
            case 12:
                jpc jpcVar = (jpc) obj;
                AnimatorSet animatorSet2 = jpcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jpcVar.n1.setVisibility(4);
                    }
                    jpcVar.o1 = null;
                    break;
                }
                break;
            case 13:
                f0d f0dVar = (f0d) obj;
                f0dVar.w = null;
                if (z) {
                    TextView[] textViewArr = f0dVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!f0dVar.H && (drawable = (drawableArr = f0dVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                f0dVar.H = false;
                if (!f0dVar.P) {
                    f0dVar.n = f0dVar.r;
                }
                f0dVar.s = 0.0f;
                f0dVar.invalidate();
                break;
            case 14:
                l9d l9dVar = (l9d) obj;
                AnimatorSet animatorSet3 = l9dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l9dVar.f = null;
                    if (!z) {
                        l9dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 15:
                pbd pbdVar = (pbd) obj;
                cu0 cu0Var = pbdVar.W;
                if (!pbdVar.U) {
                    cu0Var.setVisibility(8);
                    cu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                pbdVar.V = f;
                cu0Var.setAlpha(f);
                pbdVar.invalidate();
                if (!pbdVar.U) {
                    cu0Var.clearFocus();
                    bm.x1(cu0Var);
                    break;
                } else {
                    cu0Var.requestFocus();
                    bm.I3(cu0Var);
                    break;
                }
            default:
                tu tuVar = (tu) obj;
                cu0 cu0Var2 = tuVar.c0;
                if (!tuVar.a0) {
                    cu0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                tuVar.b0 = f;
                cu0Var2.setAlpha(f);
                tuVar.j(tuVar.b0);
                tuVar.S.setTranslationX(bm.M(56.0f) * tuVar.b0);
                tuVar.P.setTranslationX(bm.M(112.0f) * tuVar.b0);
                tuVar.invalidate();
                break;
        }
    }
}
