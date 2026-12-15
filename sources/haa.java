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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class haa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ haa(byte b, Object obj, boolean z) {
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
                ((zka) obj).n = null;
                break;
            case 2:
                ((qsa) obj).T1 = null;
                break;
            case 12:
                pkc pkcVar = (pkc) obj;
                AnimatorSet animatorSet = pkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pkcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                emc emcVar = (emc) obj;
                AnimatorSet animatorSet2 = emcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    emcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                a6d a6dVar = (a6d) obj;
                AnimatorSet animatorSet3 = a6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    a6dVar.f = null;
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
        fi5 fi5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                iaa iaaVar = (iaa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = iaaVar.w;
                float f2 = z ? 1.0f : 0.0f;
                iaaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(iaaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(iaaVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                iaaVar.O = null;
                break;
            case 1:
                zka zkaVar = (zka) obj;
                if (zkaVar.n != null && (fi5Var = zkaVar.r) != null) {
                    if (!z) {
                        fi5Var.setVisibility(4);
                    }
                    zkaVar.n = null;
                    break;
                }
                break;
            case 2:
                qsa qsaVar = (qsa) obj;
                if (qsaVar.T1 != null) {
                    qsaVar.T1 = null;
                    if (!z) {
                        qsaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                tsa tsaVar = (tsa) obj;
                ValueAnimator valueAnimator = tsaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    tsaVar.C0 = z ? 1.0f : 0.0f;
                    tsaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                qjb qjbVar = (qjb) obj;
                if (z) {
                    qjbVar.setVisibility(8);
                }
                qjbVar.c = null;
                break;
            case 5:
                ulb ulbVar = (ulb) obj;
                if (!z) {
                    ulbVar.W0.setVisibility(8);
                }
                ulbVar.g2 = null;
                break;
            case 6:
                nmb nmbVar = (nmb) obj;
                nmbVar.J0.e();
                nmbVar.f0 = z ? nmbVar.x.c : 0.0f;
                ef8 currentPeerView = nmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                nmbVar.w.invalidate();
                nmbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                h1c h1cVar = (h1c) obj;
                h1cVar.N = z ? 1.0f : 0.0f;
                h1cVar.invalidate();
                break;
            case 8:
                ((s3c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                rbc rbcVar = (rbc) obj;
                long j = rbcVar.f;
                if (rbcVar.e0 == animator) {
                    rbcVar.V = z ? 1.0f : 0.0f;
                    rbcVar.m();
                    rbcVar.W = false;
                    ImageView imageView = rbcVar.I;
                    boolean z2 = rbcVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = rbcVar.H;
                    if (!rbcVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    rbcVar.e0 = null;
                    lj7.s1(rbcVar.e).a4.edit().putBoolean(d37.n(j, "topicssidetabs"), rbcVar.U).putBoolean(d37.n(j, "topicssidetabsb"), rbcVar.T).apply();
                    Boolean bool = rbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = rbcVar.d0.booleanValue();
                        rbcVar.d0 = null;
                        rbcVar.a(booleanValue);
                    }
                    bm.f3(new cub(this, (byte) 18));
                    break;
                }
                break;
            case 10:
                mbc mbcVar = (mbc) obj;
                mbcVar.G = z ? 1.0f : 0.0f;
                mbcVar.h();
                break;
            case 11:
                qbc qbcVar = (qbc) obj;
                qbcVar.V = z ? 1.0f : 0.0f;
                qbcVar.h();
                qbcVar.g();
                break;
            case 12:
                pkc pkcVar = (pkc) obj;
                AnimatorSet animatorSet = pkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        pkcVar.k1.setVisibility(4);
                    }
                    pkcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                emc emcVar = (emc) obj;
                AnimatorSet animatorSet2 = emcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        emcVar.n1.setVisibility(4);
                    }
                    emcVar.o1 = null;
                    break;
                }
                break;
            case 14:
                twc twcVar = (twc) obj;
                twcVar.w = null;
                if (z) {
                    TextView[] textViewArr = twcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!twcVar.H && (drawable = (drawableArr = twcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                twcVar.H = false;
                if (!twcVar.P) {
                    twcVar.n = twcVar.r;
                }
                twcVar.s = 0.0f;
                twcVar.invalidate();
                break;
            case 15:
                a6d a6dVar = (a6d) obj;
                AnimatorSet animatorSet3 = a6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    a6dVar.f = null;
                    if (!z) {
                        a6dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 16:
                e8d e8dVar = (e8d) obj;
                gu0 gu0Var = e8dVar.W;
                if (!e8dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                e8dVar.V = f;
                gu0Var.setAlpha(f);
                e8dVar.invalidate();
                if (e8dVar.U) {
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
