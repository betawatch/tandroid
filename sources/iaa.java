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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class iaa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ iaa(byte b, Object obj, boolean z) {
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
                ((ala) obj).n = null;
                break;
            case 2:
                ((rsa) obj).T1 = null;
                break;
            case 12:
                rkc rkcVar = (rkc) obj;
                AnimatorSet animatorSet = rkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    rkcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                gmc gmcVar = (gmc) obj;
                AnimatorSet animatorSet2 = gmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    gmcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                c6d c6dVar = (c6d) obj;
                AnimatorSet animatorSet3 = c6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c6dVar.f = null;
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
        gi5 gi5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                jaa jaaVar = (jaa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = jaaVar.w;
                float f2 = z ? 1.0f : 0.0f;
                jaaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(jaaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(jaaVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                jaaVar.O = null;
                break;
            case 1:
                ala alaVar = (ala) obj;
                if (alaVar.n != null && (gi5Var = alaVar.r) != null) {
                    if (!z) {
                        gi5Var.setVisibility(4);
                    }
                    alaVar.n = null;
                    break;
                }
                break;
            case 2:
                rsa rsaVar = (rsa) obj;
                if (rsaVar.T1 != null) {
                    rsaVar.T1 = null;
                    if (!z) {
                        rsaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                usa usaVar = (usa) obj;
                ValueAnimator valueAnimator = usaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    usaVar.C0 = z ? 1.0f : 0.0f;
                    usaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                tjb tjbVar = (tjb) obj;
                if (z) {
                    tjbVar.setVisibility(8);
                }
                tjbVar.c = null;
                break;
            case 5:
                xlb xlbVar = (xlb) obj;
                if (!z) {
                    xlbVar.W0.setVisibility(8);
                }
                xlbVar.g2 = null;
                break;
            case 6:
                qmb qmbVar = (qmb) obj;
                qmbVar.J0.e();
                qmbVar.f0 = z ? qmbVar.x.c : 0.0f;
                ff8 currentPeerView = qmbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                qmbVar.w.invalidate();
                qmbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                j1c j1cVar = (j1c) obj;
                j1cVar.N = z ? 1.0f : 0.0f;
                j1cVar.invalidate();
                break;
            case 8:
                ((u3c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                tbc tbcVar = (tbc) obj;
                long j = tbcVar.f;
                if (tbcVar.e0 == animator) {
                    tbcVar.V = z ? 1.0f : 0.0f;
                    tbcVar.m();
                    tbcVar.W = false;
                    ImageView imageView = tbcVar.I;
                    boolean z2 = tbcVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = tbcVar.H;
                    if (!tbcVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    tbcVar.e0 = null;
                    mj7.s1(tbcVar.e).a4.edit().putBoolean(e37.n(j, "topicssidetabs"), tbcVar.U).putBoolean(e37.n(j, "topicssidetabsb"), tbcVar.T).apply();
                    Boolean bool = tbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = tbcVar.d0.booleanValue();
                        tbcVar.d0 = null;
                        tbcVar.a(booleanValue);
                    }
                    bm.f3(new fub(this, (byte) 18));
                    break;
                }
                break;
            case 10:
                obc obcVar = (obc) obj;
                obcVar.G = z ? 1.0f : 0.0f;
                obcVar.h();
                break;
            case 11:
                sbc sbcVar = (sbc) obj;
                sbcVar.V = z ? 1.0f : 0.0f;
                sbcVar.h();
                sbcVar.g();
                break;
            case 12:
                rkc rkcVar = (rkc) obj;
                AnimatorSet animatorSet = rkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        rkcVar.k1.setVisibility(4);
                    }
                    rkcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                gmc gmcVar = (gmc) obj;
                AnimatorSet animatorSet2 = gmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        gmcVar.n1.setVisibility(4);
                    }
                    gmcVar.o1 = null;
                    break;
                }
                break;
            case 14:
                wwc wwcVar = (wwc) obj;
                wwcVar.w = null;
                if (z) {
                    TextView[] textViewArr = wwcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!wwcVar.H && (drawable = (drawableArr = wwcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                wwcVar.H = false;
                if (!wwcVar.P) {
                    wwcVar.n = wwcVar.r;
                }
                wwcVar.s = 0.0f;
                wwcVar.invalidate();
                break;
            case 15:
                c6d c6dVar = (c6d) obj;
                AnimatorSet animatorSet3 = c6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c6dVar.f = null;
                    if (!z) {
                        c6dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 16:
                g8d g8dVar = (g8d) obj;
                gu0 gu0Var = g8dVar.W;
                if (!g8dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                g8dVar.V = f;
                gu0Var.setAlpha(f);
                g8dVar.invalidate();
                if (g8dVar.U) {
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
