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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kaa extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ kaa(byte b, Object obj, boolean z) {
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
                ((cla) obj).n = null;
                break;
            case 2:
                ((tsa) obj).T1 = null;
                break;
            case 12:
                tkc tkcVar = (tkc) obj;
                AnimatorSet animatorSet = tkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tkcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                jmc jmcVar = (jmc) obj;
                AnimatorSet animatorSet2 = jmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jmcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                e6d e6dVar = (e6d) obj;
                AnimatorSet animatorSet3 = e6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    e6dVar.f = null;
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
        ii5 ii5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                laa laaVar = (laa) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = laaVar.w;
                float f2 = z ? 1.0f : 0.0f;
                laaVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(f73.g.getInterpolation(laaVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(laaVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                laaVar.O = null;
                break;
            case 1:
                cla claVar = (cla) obj;
                if (claVar.n != null && (ii5Var = claVar.r) != null) {
                    if (!z) {
                        ii5Var.setVisibility(4);
                    }
                    claVar.n = null;
                    break;
                }
                break;
            case 2:
                tsa tsaVar = (tsa) obj;
                if (tsaVar.T1 != null) {
                    tsaVar.T1 = null;
                    if (!z) {
                        tsaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                wsa wsaVar = (wsa) obj;
                ValueAnimator valueAnimator = wsaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    wsaVar.C0 = z ? 1.0f : 0.0f;
                    wsaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                vjb vjbVar = (vjb) obj;
                if (z) {
                    vjbVar.setVisibility(8);
                }
                vjbVar.c = null;
                break;
            case 5:
                zlb zlbVar = (zlb) obj;
                if (!z) {
                    zlbVar.W0.setVisibility(8);
                }
                zlbVar.g2 = null;
                break;
            case 6:
                smb smbVar = (smb) obj;
                smbVar.J0.e();
                smbVar.f0 = z ? smbVar.x.c : 0.0f;
                hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                smbVar.w.invalidate();
                smbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                l1c l1cVar = (l1c) obj;
                l1cVar.N = z ? 1.0f : 0.0f;
                l1cVar.invalidate();
                break;
            case 8:
                ((w3c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                vbc vbcVar = (vbc) obj;
                long j = vbcVar.f;
                if (vbcVar.e0 == animator) {
                    vbcVar.V = z ? 1.0f : 0.0f;
                    vbcVar.m();
                    vbcVar.W = false;
                    ImageView imageView = vbcVar.I;
                    boolean z2 = vbcVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = vbcVar.H;
                    if (!vbcVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    vbcVar.e0 = null;
                    oj7.s1(vbcVar.e).a4.edit().putBoolean(g37.n(j, "topicssidetabs"), vbcVar.U).putBoolean(g37.n(j, "topicssidetabsb"), vbcVar.T).apply();
                    Boolean bool = vbcVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = vbcVar.d0.booleanValue();
                        vbcVar.d0 = null;
                        vbcVar.a(booleanValue);
                    }
                    bm.f3(new wrb(this, (byte) 19));
                    break;
                }
                break;
            case 10:
                qbc qbcVar = (qbc) obj;
                qbcVar.G = z ? 1.0f : 0.0f;
                qbcVar.h();
                break;
            case 11:
                ubc ubcVar = (ubc) obj;
                ubcVar.V = z ? 1.0f : 0.0f;
                ubcVar.h();
                ubcVar.g();
                break;
            case 12:
                tkc tkcVar = (tkc) obj;
                AnimatorSet animatorSet = tkcVar.j1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        tkcVar.k1.setVisibility(4);
                    }
                    tkcVar.j1 = null;
                    break;
                }
                break;
            case 13:
                jmc jmcVar = (jmc) obj;
                AnimatorSet animatorSet2 = jmcVar.o1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jmcVar.n1.setVisibility(4);
                    }
                    jmcVar.o1 = null;
                    break;
                }
                break;
            case 14:
                ywc ywcVar = (ywc) obj;
                ywcVar.w = null;
                if (z) {
                    TextView[] textViewArr = ywcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!ywcVar.H && (drawable = (drawableArr = ywcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                ywcVar.H = false;
                if (!ywcVar.P) {
                    ywcVar.n = ywcVar.r;
                }
                ywcVar.s = 0.0f;
                ywcVar.invalidate();
                break;
            case 15:
                e6d e6dVar = (e6d) obj;
                AnimatorSet animatorSet3 = e6dVar.f;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    e6dVar.f = null;
                    if (!z) {
                        e6dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 16:
                i8d i8dVar = (i8d) obj;
                gu0 gu0Var = i8dVar.W;
                if (!i8dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                i8dVar.V = f;
                gu0Var.setAlpha(f);
                i8dVar.invalidate();
                if (i8dVar.U) {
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
