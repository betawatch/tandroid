// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class eaa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eaa(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 1:
                ((wka) obj).n = null;
                break;
            case 2:
                ((nsa) obj).T1 = null;
                break;
            case 12:
                ikc ikcVar = (ikc) obj;
                AnimatorSet animatorSet = ikcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ikcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                xlc xlcVar = (xlc) obj;
                AnimatorSet animatorSet2 = xlcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    xlcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                q5d q5dVar = (q5d) obj;
                AnimatorSet animatorSet3 = q5dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q5dVar.f = null;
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
        di5 di5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                faa faaVar = (faa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = faaVar.w;
                float f2 = z ? 1.0f : 0.0f;
                faaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(faaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(faaVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                faaVar.O = null;
                break;
            case 1:
                wka wkaVar = (wka) obj;
                if (wkaVar.n != null && (di5Var = wkaVar.r) != null) {
                    if (!z) {
                        di5Var.setVisibility(4);
                    }
                    wkaVar.n = null;
                    break;
                }
                break;
            case 2:
                nsa nsaVar = (nsa) obj;
                if (nsaVar.T1 != null) {
                    nsaVar.T1 = null;
                    if (!z) {
                        nsaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                qsa qsaVar = (qsa) obj;
                ValueAnimator valueAnimator = qsaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    qsaVar.C0 = z ? 1.0f : 0.0f;
                    qsaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                jjb jjbVar = (jjb) obj;
                if (z) {
                    jjbVar.setVisibility(8);
                }
                jjbVar.c = null;
                break;
            case 5:
                nlb nlbVar = (nlb) obj;
                if (!z) {
                    nlbVar.W0.setVisibility(8);
                }
                nlbVar.g2 = null;
                break;
            case 6:
                gmb gmbVar = (gmb) obj;
                gmbVar.J0.e();
                gmbVar.f0 = z ? gmbVar.x.c : 0.0f;
                bf8 currentPeerView = gmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                gmbVar.w.invalidate();
                gmbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                a1c a1cVar = (a1c) obj;
                a1cVar.N = z ? 1.0f : 0.0f;
                a1cVar.invalidate();
                break;
            case 8:
                ((l3c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                kbc kbcVar = (kbc) obj;
                long j = kbcVar.f;
                if (kbcVar.e0 == animator) {
                    kbcVar.V = z ? 1.0f : 0.0f;
                    kbcVar.m();
                    kbcVar.W = false;
                    ImageView imageView = kbcVar.I;
                    boolean z2 = kbcVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = kbcVar.H;
                    if (!kbcVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    kbcVar.e0 = null;
                    ij7.s1(kbcVar.e).a4.edit().putBoolean(a37.n(j, "topicssidetabs"), kbcVar.U).putBoolean(a37.n(j, "topicssidetabsb"), kbcVar.T).apply();
                    Boolean bool = kbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = kbcVar.d0.booleanValue();
                        kbcVar.d0 = null;
                        kbcVar.a(booleanValue);
                    }
                    bm.f3(new vtb(this, (byte) 18));
                    break;
                }
                break;
            case 10:
                fbc fbcVar = (fbc) obj;
                fbcVar.G = z ? 1.0f : 0.0f;
                fbcVar.h();
                break;
            case 11:
                jbc jbcVar = (jbc) obj;
                jbcVar.V = z ? 1.0f : 0.0f;
                jbcVar.h();
                jbcVar.g();
                break;
            case 12:
                ikc ikcVar = (ikc) obj;
                AnimatorSet animatorSet = ikcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        ikcVar.k1.setVisibility(4);
                    }
                    ikcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                xlc xlcVar = (xlc) obj;
                AnimatorSet animatorSet2 = xlcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        xlcVar.n1.setVisibility(4);
                    }
                    xlcVar.o1 = null;
                    break;
                }
                break;
            case 14:
                lwc lwcVar = (lwc) obj;
                lwcVar.w = null;
                if (z) {
                    TextView[] textViewArr = lwcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!lwcVar.H && (drawable = (drawableArr = lwcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                lwcVar.H = false;
                if (!lwcVar.P) {
                    lwcVar.n = lwcVar.r;
                }
                lwcVar.s = 0.0f;
                lwcVar.invalidate();
                break;
            case 15:
                q5d q5dVar = (q5d) obj;
                AnimatorSet animatorSet3 = q5dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q5dVar.f = null;
                    if (!z) {
                        q5dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 16:
                u7d u7dVar = (u7d) obj;
                gu0 gu0Var = u7dVar.W;
                if (!u7dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                u7dVar.V = f;
                gu0Var.setAlpha(f);
                u7dVar.invalidate();
                if (u7dVar.U) {
                    gu0Var.requestFocus();
                    bm.H3(gu0Var);
                    break;
                } else {
                    gu0Var.clearFocus();
                    bm.w1(gu0Var);
                    break;
                }
            default:
                tu tuVar = (tu) obj;
                gu0 gu0Var2 = tuVar.c0;
                if (!tuVar.a0) {
                    gu0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                tuVar.b0 = f;
                gu0Var2.setAlpha(f);
                tuVar.j(tuVar.b0);
                tuVar.S.setTranslationX(bm.M(56.0f) * tuVar.b0);
                tuVar.P.setTranslationX(bm.M(112.0f) * tuVar.b0);
                tuVar.invalidate();
                break;
        }
    }
}
