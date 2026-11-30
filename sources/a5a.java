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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class a5a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a5a(byte b, Object obj, boolean z) {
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
                ((mfa) obj).n = null;
                break;
            case 2:
                ((yma) obj).R1 = null;
                break;
            case 12:
                nbc nbcVar = (nbc) obj;
                AnimatorSet animatorSet = nbcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    nbcVar.J = null;
                    break;
                }
                break;
            case 13:
                hec hecVar = (hec) obj;
                AnimatorSet animatorSet2 = hecVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    hecVar.n1 = null;
                    break;
                }
                break;
            case 14:
                vfc vfcVar = (vfc) obj;
                AnimatorSet animatorSet3 = vfcVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    vfcVar.s1 = null;
                    break;
                }
                break;
            case 16:
                qzc qzcVar = (qzc) obj;
                AnimatorSet animatorSet4 = qzcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qzcVar.f = null;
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
        xd5 xd5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                b5a b5aVar = (b5a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = b5aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                b5aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(v43.g.getInterpolation(b5aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = hl.s(b5aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * hl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                b5aVar.O = null;
                break;
            case 1:
                mfa mfaVar = (mfa) obj;
                if (mfaVar.n != null && (xd5Var = mfaVar.r) != null) {
                    if (!z) {
                        xd5Var.setVisibility(4);
                    }
                    mfaVar.n = null;
                    break;
                }
                break;
            case 2:
                yma ymaVar = (yma) obj;
                if (ymaVar.R1 != null) {
                    ymaVar.R1 = null;
                    if (!z) {
                        ymaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                cna cnaVar = (cna) obj;
                ValueAnimator valueAnimator = cnaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    cnaVar.C0 = z ? 1.0f : 0.0f;
                    cnaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                ndb ndbVar = (ndb) obj;
                if (z) {
                    ndbVar.setVisibility(8);
                }
                ndbVar.c = null;
                break;
            case 5:
                qfb qfbVar = (qfb) obj;
                if (!z) {
                    qfbVar.W0.setVisibility(8);
                }
                qfbVar.g2 = null;
                break;
            case 6:
                jgb jgbVar = (jgb) obj;
                jgbVar.J0.e();
                jgbVar.f0 = z ? jgbVar.x.c : 0.0f;
                t98 currentPeerView = jgbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                jgbVar.w.invalidate();
                jgbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                xub xubVar = (xub) obj;
                xubVar.N = z ? 1.0f : 0.0f;
                xubVar.invalidate();
                break;
            case 8:
                ((ixb) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                j5c j5cVar = (j5c) obj;
                long j = j5cVar.f;
                if (j5cVar.e0 == animator) {
                    j5cVar.V = z ? 1.0f : 0.0f;
                    j5cVar.m();
                    j5cVar.W = false;
                    ImageView imageView = j5cVar.I;
                    boolean z2 = j5cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = j5cVar.H;
                    if (!j5cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    j5cVar.e0 = null;
                    ef7.s1(j5cVar.e).Y3.edit().putBoolean(uv6.n(j, "topicssidetabs"), j5cVar.U).putBoolean(uv6.n(j, "topicssidetabsb"), j5cVar.T).apply();
                    Boolean bool = j5cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = j5cVar.d0.booleanValue();
                        j5cVar.d0 = null;
                        j5cVar.a(booleanValue);
                    }
                    hl.d3(new y1c(this, (byte) 3));
                    break;
                }
                break;
            case 10:
                e5c e5cVar = (e5c) obj;
                e5cVar.G = z ? 1.0f : 0.0f;
                e5cVar.h();
                break;
            case 11:
                i5c i5cVar = (i5c) obj;
                i5cVar.V = z ? 1.0f : 0.0f;
                i5cVar.h();
                i5cVar.g();
                break;
            case 12:
                nbc nbcVar = (nbc) obj;
                AnimatorSet animatorSet = nbcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        nbcVar.e.setVisibility(4);
                        break;
                    } else {
                        nbcVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                hec hecVar = (hec) obj;
                AnimatorSet animatorSet2 = hecVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        hecVar.o1.setVisibility(4);
                    }
                    hecVar.n1 = null;
                    break;
                }
                break;
            case 14:
                vfc vfcVar = (vfc) obj;
                AnimatorSet animatorSet3 = vfcVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        vfcVar.r1.setVisibility(4);
                    }
                    vfcVar.s1 = null;
                    break;
                }
                break;
            case 15:
                nqc nqcVar = (nqc) obj;
                nqcVar.w = null;
                if (z) {
                    TextView[] textViewArr = nqcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!nqcVar.H && (drawable = (drawableArr = nqcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                nqcVar.H = false;
                if (!nqcVar.P) {
                    nqcVar.n = nqcVar.r;
                }
                nqcVar.s = 0.0f;
                nqcVar.invalidate();
                break;
            case 16:
                qzc qzcVar = (qzc) obj;
                AnimatorSet animatorSet4 = qzcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    qzcVar.f = null;
                    if (!z) {
                        qzcVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                r1d r1dVar = (r1d) obj;
                xs0 xs0Var = r1dVar.W;
                if (!r1dVar.U) {
                    xs0Var.setVisibility(8);
                    xs0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                r1dVar.V = f;
                xs0Var.setAlpha(f);
                r1dVar.invalidate();
                if (r1dVar.U) {
                    xs0Var.requestFocus();
                    hl.F3(xs0Var);
                    break;
                } else {
                    xs0Var.clearFocus();
                    hl.u1(xs0Var);
                    break;
                }
            default:
                wt wtVar = (wt) obj;
                xs0 xs0Var2 = wtVar.c0;
                if (!wtVar.a0) {
                    xs0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                wtVar.b0 = f;
                xs0Var2.setAlpha(f);
                wtVar.j(wtVar.b0);
                wtVar.S.setTranslationX(hl.M(56.0f) * wtVar.b0);
                wtVar.P.setTranslationX(hl.M(112.0f) * wtVar.b0);
                wtVar.invalidate();
                break;
        }
    }
}
