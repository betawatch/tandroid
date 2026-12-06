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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class m8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ m8a(byte b, Object obj, boolean z) {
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
                ((yia) obj).n = null;
                break;
            case 2:
                ((oqa) obj).T1 = null;
                break;
            case 12:
                lfc lfcVar = (lfc) obj;
                AnimatorSet animatorSet = lfcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    lfcVar.J = null;
                    break;
                }
                break;
            case 13:
                fic ficVar = (fic) obj;
                AnimatorSet animatorSet2 = ficVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ficVar.j1 = null;
                    break;
                }
                break;
            case 14:
                ujc ujcVar = (ujc) obj;
                AnimatorSet animatorSet3 = ujcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ujcVar.o1 = null;
                    break;
                }
                break;
            case 16:
                m3d m3dVar = (m3d) obj;
                AnimatorSet animatorSet4 = m3dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    m3dVar.f = null;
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
        eg5 eg5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                n8a n8aVar = (n8a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = n8aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                n8aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(n63.g.getInterpolation(n8aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = ul.s(n8aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * ul.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                n8aVar.O = null;
                break;
            case 1:
                yia yiaVar = (yia) obj;
                if (yiaVar.n != null && (eg5Var = yiaVar.r) != null) {
                    if (!z) {
                        eg5Var.setVisibility(4);
                    }
                    yiaVar.n = null;
                    break;
                }
                break;
            case 2:
                oqa oqaVar = (oqa) obj;
                if (oqaVar.T1 != null) {
                    oqaVar.T1 = null;
                    if (!z) {
                        oqaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                sqa sqaVar = (sqa) obj;
                ValueAnimator valueAnimator = sqaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    sqaVar.C0 = z ? 1.0f : 0.0f;
                    sqaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                hhb hhbVar = (hhb) obj;
                if (z) {
                    hhbVar.setVisibility(8);
                }
                hhbVar.c = null;
                break;
            case 5:
                kjb kjbVar = (kjb) obj;
                if (!z) {
                    kjbVar.W0.setVisibility(8);
                }
                kjbVar.g2 = null;
                break;
            case 6:
                dkb dkbVar = (dkb) obj;
                dkbVar.J0.e();
                dkbVar.f0 = z ? dkbVar.x.c : 0.0f;
                dd8 currentPeerView = dkbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                dkbVar.w.invalidate();
                dkbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                uyb uybVar = (uyb) obj;
                uybVar.N = z ? 1.0f : 0.0f;
                uybVar.invalidate();
                break;
            case 8:
                ((f1c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                d9c d9cVar = (d9c) obj;
                long j = d9cVar.f;
                if (d9cVar.e0 == animator) {
                    d9cVar.V = z ? 1.0f : 0.0f;
                    d9cVar.m();
                    d9cVar.W = false;
                    ImageView imageView = d9cVar.I;
                    boolean z2 = d9cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = d9cVar.H;
                    if (!d9cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    d9cVar.e0 = null;
                    qh7.s1(d9cVar.e).a4.edit().putBoolean(ez6.n(j, "topicssidetabs"), d9cVar.U).putBoolean(ez6.n(j, "topicssidetabsb"), d9cVar.T).apply();
                    Boolean bool = d9cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = d9cVar.d0.booleanValue();
                        d9cVar.d0 = null;
                        d9cVar.a(booleanValue);
                    }
                    ul.e3(new wub(this, (byte) 11));
                    break;
                }
                break;
            case 10:
                y8c y8cVar = (y8c) obj;
                y8cVar.G = z ? 1.0f : 0.0f;
                y8cVar.h();
                break;
            case 11:
                c9c c9cVar = (c9c) obj;
                c9cVar.V = z ? 1.0f : 0.0f;
                c9cVar.h();
                c9cVar.g();
                break;
            case 12:
                lfc lfcVar = (lfc) obj;
                AnimatorSet animatorSet = lfcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        lfcVar.e.setVisibility(4);
                        break;
                    } else {
                        lfcVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                fic ficVar = (fic) obj;
                AnimatorSet animatorSet2 = ficVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ficVar.k1.setVisibility(4);
                    }
                    ficVar.j1 = null;
                    break;
                }
                break;
            case 14:
                ujc ujcVar = (ujc) obj;
                AnimatorSet animatorSet3 = ujcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        ujcVar.n1.setVisibility(4);
                    }
                    ujcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                juc jucVar = (juc) obj;
                jucVar.w = null;
                if (z) {
                    TextView[] textViewArr = jucVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!jucVar.H && (drawable = (drawableArr = jucVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                jucVar.H = false;
                if (!jucVar.P) {
                    jucVar.n = jucVar.r;
                }
                jucVar.s = 0.0f;
                jucVar.invalidate();
                break;
            case 16:
                m3d m3dVar = (m3d) obj;
                AnimatorSet animatorSet4 = m3dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    m3dVar.f = null;
                    if (!z) {
                        m3dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                r5d r5dVar = (r5d) obj;
                bu0 bu0Var = r5dVar.W;
                if (!r5dVar.U) {
                    bu0Var.setVisibility(8);
                    bu0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                r5dVar.V = f;
                bu0Var.setAlpha(f);
                r5dVar.invalidate();
                if (r5dVar.U) {
                    bu0Var.requestFocus();
                    ul.G3(bu0Var);
                    break;
                } else {
                    bu0Var.clearFocus();
                    ul.v1(bu0Var);
                    break;
                }
            default:
                ou ouVar = (ou) obj;
                bu0 bu0Var2 = ouVar.c0;
                if (!ouVar.a0) {
                    bu0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                ouVar.b0 = f;
                bu0Var2.setAlpha(f);
                ouVar.j(ouVar.b0);
                ouVar.S.setTranslationX(ul.M(56.0f) * ouVar.b0);
                ouVar.P.setTranslationX(ul.M(112.0f) * ouVar.b0);
                ouVar.invalidate();
                break;
        }
    }
}
