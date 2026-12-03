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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class t6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t6a(byte b, Object obj, boolean z) {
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
                ((gha) obj).n = null;
                break;
            case 2:
                ((uoa) obj).R1 = null;
                break;
            case 12:
                pdc pdcVar = (pdc) obj;
                AnimatorSet animatorSet = pdcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    pdcVar.J = null;
                    break;
                }
                break;
            case 13:
                jgc jgcVar = (jgc) obj;
                AnimatorSet animatorSet2 = jgcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jgcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet3 = yhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    yhcVar.o1 = null;
                    break;
                }
                break;
            case 16:
                p1d p1dVar = (p1d) obj;
                AnimatorSet animatorSet4 = p1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    p1dVar.f = null;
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
        qf5 qf5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                u6a u6aVar = (u6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u6aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                u6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(u6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = ol.s(u6aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * ol.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                u6aVar.O = null;
                break;
            case 1:
                gha ghaVar = (gha) obj;
                if (ghaVar.n != null && (qf5Var = ghaVar.r) != null) {
                    if (!z) {
                        qf5Var.setVisibility(4);
                    }
                    ghaVar.n = null;
                    break;
                }
                break;
            case 2:
                uoa uoaVar = (uoa) obj;
                if (uoaVar.R1 != null) {
                    uoaVar.R1 = null;
                    if (!z) {
                        uoaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                yoa yoaVar = (yoa) obj;
                ValueAnimator valueAnimator = yoaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    yoaVar.C0 = z ? 1.0f : 0.0f;
                    yoaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                lfb lfbVar = (lfb) obj;
                if (z) {
                    lfbVar.setVisibility(8);
                }
                lfbVar.c = null;
                break;
            case 5:
                ohb ohbVar = (ohb) obj;
                if (!z) {
                    ohbVar.W0.setVisibility(8);
                }
                ohbVar.g2 = null;
                break;
            case 6:
                hib hibVar = (hib) obj;
                hibVar.J0.e();
                hibVar.f0 = z ? hibVar.x.c : 0.0f;
                ob8 currentPeerView = hibVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                hibVar.w.invalidate();
                hibVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                xwb xwbVar = (xwb) obj;
                xwbVar.N = z ? 1.0f : 0.0f;
                xwbVar.invalidate();
                break;
            case 8:
                ((jzb) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                j7c j7cVar = (j7c) obj;
                long j = j7cVar.f;
                if (j7cVar.e0 == animator) {
                    j7cVar.V = z ? 1.0f : 0.0f;
                    j7cVar.m();
                    j7cVar.W = false;
                    ImageView imageView = j7cVar.I;
                    boolean z2 = j7cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = j7cVar.H;
                    if (!j7cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    j7cVar.e0 = null;
                    zg7.s1(j7cVar.e).Y3.edit().putBoolean(ny6.n(j, "topicssidetabs"), j7cVar.U).putBoolean(ny6.n(j, "topicssidetabsb"), j7cVar.T).apply();
                    Boolean bool = j7cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = j7cVar.d0.booleanValue();
                        j7cVar.d0 = null;
                        j7cVar.a(booleanValue);
                    }
                    ol.d3(new dyb(this, (byte) 5));
                    break;
                }
                break;
            case 10:
                e7c e7cVar = (e7c) obj;
                e7cVar.G = z ? 1.0f : 0.0f;
                e7cVar.h();
                break;
            case 11:
                i7c i7cVar = (i7c) obj;
                i7cVar.V = z ? 1.0f : 0.0f;
                i7cVar.h();
                i7cVar.g();
                break;
            case 12:
                pdc pdcVar = (pdc) obj;
                AnimatorSet animatorSet = pdcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        pdcVar.e.setVisibility(4);
                        break;
                    } else {
                        pdcVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                jgc jgcVar = (jgc) obj;
                AnimatorSet animatorSet2 = jgcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        jgcVar.k1.setVisibility(4);
                    }
                    jgcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet3 = yhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        yhcVar.n1.setVisibility(4);
                    }
                    yhcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                nsc nscVar = (nsc) obj;
                nscVar.w = null;
                if (z) {
                    TextView[] textViewArr = nscVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!nscVar.H && (drawable = (drawableArr = nscVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                nscVar.H = false;
                if (!nscVar.P) {
                    nscVar.n = nscVar.r;
                }
                nscVar.s = 0.0f;
                nscVar.invalidate();
                break;
            case 16:
                p1d p1dVar = (p1d) obj;
                AnimatorSet animatorSet4 = p1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    p1dVar.f = null;
                    if (!z) {
                        p1dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                u3d u3dVar = (u3d) obj;
                vt0 vt0Var = u3dVar.W;
                if (!u3dVar.U) {
                    vt0Var.setVisibility(8);
                    vt0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                u3dVar.V = f;
                vt0Var.setAlpha(f);
                u3dVar.invalidate();
                if (u3dVar.U) {
                    vt0Var.requestFocus();
                    ol.F3(vt0Var);
                    break;
                } else {
                    vt0Var.clearFocus();
                    ol.u1(vt0Var);
                    break;
                }
            default:
                iu iuVar = (iu) obj;
                vt0 vt0Var2 = iuVar.c0;
                if (!iuVar.a0) {
                    vt0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                iuVar.b0 = f;
                vt0Var2.setAlpha(f);
                iuVar.j(iuVar.b0);
                iuVar.S.setTranslationX(ol.M(56.0f) * iuVar.b0);
                iuVar.P.setTranslationX(ol.M(112.0f) * iuVar.b0);
                iuVar.invalidate();
                break;
        }
    }
}
