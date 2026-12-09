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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h9a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ h9a(byte b, Object obj, boolean z) {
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
                ((tja) obj).n = null;
                break;
            case 2:
                ((kra) obj).T1 = null;
                break;
            case 12:
                fgc fgcVar = (fgc) obj;
                AnimatorSet animatorSet = fgcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    fgcVar.J = null;
                    break;
                }
                break;
            case 13:
                zic zicVar = (zic) obj;
                AnimatorSet animatorSet2 = zicVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    zicVar.j1 = null;
                    break;
                }
                break;
            case 14:
                nkc nkcVar = (nkc) obj;
                AnimatorSet animatorSet3 = nkcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    nkcVar.o1 = null;
                    break;
                }
                break;
            case 16:
                h4d h4dVar = (h4d) obj;
                AnimatorSet animatorSet4 = h4dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    h4dVar.f = null;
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
        ih5 ih5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                i9a i9aVar = (i9a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = i9aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                i9aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t63.g.getInterpolation(i9aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = bm.s(i9aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * bm.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                i9aVar.O = null;
                break;
            case 1:
                tja tjaVar = (tja) obj;
                if (tjaVar.n != null && (ih5Var = tjaVar.r) != null) {
                    if (!z) {
                        ih5Var.setVisibility(4);
                    }
                    tjaVar.n = null;
                    break;
                }
                break;
            case 2:
                kra kraVar = (kra) obj;
                if (kraVar.T1 != null) {
                    kraVar.T1 = null;
                    if (!z) {
                        kraVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                ora oraVar = (ora) obj;
                ValueAnimator valueAnimator = oraVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    oraVar.C0 = z ? 1.0f : 0.0f;
                    oraVar.B0 = null;
                    break;
                }
                break;
            case 4:
                dib dibVar = (dib) obj;
                if (z) {
                    dibVar.setVisibility(8);
                }
                dibVar.c = null;
                break;
            case 5:
                gkb gkbVar = (gkb) obj;
                if (!z) {
                    gkbVar.W0.setVisibility(8);
                }
                gkbVar.g2 = null;
                break;
            case 6:
                zkb zkbVar = (zkb) obj;
                zkbVar.J0.e();
                zkbVar.f0 = z ? zkbVar.x.c : 0.0f;
                ie8 currentPeerView = zkbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                zkbVar.w.invalidate();
                zkbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                ozb ozbVar = (ozb) obj;
                ozbVar.N = z ? 1.0f : 0.0f;
                ozbVar.invalidate();
                break;
            case 8:
                ((z1c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                x9c x9cVar = (x9c) obj;
                long j = x9cVar.f;
                if (x9cVar.e0 == animator) {
                    x9cVar.V = z ? 1.0f : 0.0f;
                    x9cVar.m();
                    x9cVar.W = false;
                    ImageView imageView = x9cVar.I;
                    boolean z2 = x9cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = x9cVar.H;
                    if (!x9cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    x9cVar.e0 = null;
                    xi7.s1(x9cVar.e).a4.edit().putBoolean(j07.n(j, "topicssidetabs"), x9cVar.U).putBoolean(j07.n(j, "topicssidetabsb"), x9cVar.T).apply();
                    Boolean bool = x9cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = x9cVar.d0.booleanValue();
                        x9cVar.d0 = null;
                        x9cVar.a(booleanValue);
                    }
                    bm.f3(new psb(this, (byte) 17));
                    break;
                }
                break;
            case 10:
                s9c s9cVar = (s9c) obj;
                s9cVar.G = z ? 1.0f : 0.0f;
                s9cVar.h();
                break;
            case 11:
                w9c w9cVar = (w9c) obj;
                w9cVar.V = z ? 1.0f : 0.0f;
                w9cVar.h();
                w9cVar.g();
                break;
            case 12:
                fgc fgcVar = (fgc) obj;
                AnimatorSet animatorSet = fgcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        fgcVar.e.setVisibility(4);
                        break;
                    } else {
                        fgcVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                zic zicVar = (zic) obj;
                AnimatorSet animatorSet2 = zicVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        zicVar.k1.setVisibility(4);
                    }
                    zicVar.j1 = null;
                    break;
                }
                break;
            case 14:
                nkc nkcVar = (nkc) obj;
                AnimatorSet animatorSet3 = nkcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        nkcVar.n1.setVisibility(4);
                    }
                    nkcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                bvc bvcVar = (bvc) obj;
                bvcVar.w = null;
                if (z) {
                    TextView[] textViewArr = bvcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!bvcVar.H && (drawable = (drawableArr = bvcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                bvcVar.H = false;
                if (!bvcVar.P) {
                    bvcVar.n = bvcVar.r;
                }
                bvcVar.s = 0.0f;
                bvcVar.invalidate();
                break;
            case 16:
                h4d h4dVar = (h4d) obj;
                AnimatorSet animatorSet4 = h4dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    h4dVar.f = null;
                    if (!z) {
                        h4dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                k6d k6dVar = (k6d) obj;
                gu0 gu0Var = k6dVar.W;
                if (!k6dVar.U) {
                    gu0Var.setVisibility(8);
                    gu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                k6dVar.V = f;
                gu0Var.setAlpha(f);
                k6dVar.invalidate();
                if (k6dVar.U) {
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
