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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b8a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b8a(byte b, Object obj, boolean z) {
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
                ((nia) obj).n = null;
                break;
            case 2:
                ((bqa) obj).T1 = null;
                break;
            case 12:
                efc efcVar = (efc) obj;
                AnimatorSet animatorSet = efcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    efcVar.J = null;
                    break;
                }
                break;
            case 13:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet2 = yhcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    yhcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                njc njcVar = (njc) obj;
                AnimatorSet animatorSet3 = njcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    njcVar.o1 = null;
                    break;
                }
                break;
            case 16:
                f3d f3dVar = (f3d) obj;
                AnimatorSet animatorSet4 = f3dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    f3dVar.f = null;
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
        yf5 yf5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                c8a c8aVar = (c8a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c8aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                c8aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(c8aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = pl.s(c8aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * pl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                c8aVar.O = null;
                break;
            case 1:
                nia niaVar = (nia) obj;
                if (niaVar.n != null && (yf5Var = niaVar.r) != null) {
                    if (!z) {
                        yf5Var.setVisibility(4);
                    }
                    niaVar.n = null;
                    break;
                }
                break;
            case 2:
                bqa bqaVar = (bqa) obj;
                if (bqaVar.T1 != null) {
                    bqaVar.T1 = null;
                    if (!z) {
                        bqaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                fqa fqaVar = (fqa) obj;
                ValueAnimator valueAnimator = fqaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    fqaVar.C0 = z ? 1.0f : 0.0f;
                    fqaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                ygb ygbVar = (ygb) obj;
                if (z) {
                    ygbVar.setVisibility(8);
                }
                ygbVar.c = null;
                break;
            case 5:
                bjb bjbVar = (bjb) obj;
                if (!z) {
                    bjbVar.W0.setVisibility(8);
                }
                bjbVar.g2 = null;
                break;
            case 6:
                ujb ujbVar = (ujb) obj;
                ujbVar.J0.e();
                ujbVar.f0 = z ? ujbVar.x.c : 0.0f;
                wc8 currentPeerView = ujbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ujbVar.w.invalidate();
                ujbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                nyb nybVar = (nyb) obj;
                nybVar.N = z ? 1.0f : 0.0f;
                nybVar.invalidate();
                break;
            case 8:
                ((y0c) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                x8c x8cVar = (x8c) obj;
                long j = x8cVar.f;
                if (x8cVar.e0 == animator) {
                    x8cVar.V = z ? 1.0f : 0.0f;
                    x8cVar.m();
                    x8cVar.W = false;
                    ImageView imageView = x8cVar.I;
                    boolean z2 = x8cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = x8cVar.H;
                    if (!x8cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    x8cVar.e0 = null;
                    kh7.s1(x8cVar.e).a4.edit().putBoolean(wx6.n(j, "topicssidetabs"), x8cVar.U).putBoolean(wx6.n(j, "topicssidetabsb"), x8cVar.T).apply();
                    Boolean bool = x8cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = x8cVar.d0.booleanValue();
                        x8cVar.d0 = null;
                        x8cVar.a(booleanValue);
                    }
                    pl.e3(new pub(this, (byte) 11));
                    break;
                }
                break;
            case 10:
                s8c s8cVar = (s8c) obj;
                s8cVar.G = z ? 1.0f : 0.0f;
                s8cVar.h();
                break;
            case 11:
                w8c w8cVar = (w8c) obj;
                w8cVar.V = z ? 1.0f : 0.0f;
                w8cVar.h();
                w8cVar.g();
                break;
            case 12:
                efc efcVar = (efc) obj;
                AnimatorSet animatorSet = efcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        efcVar.e.setVisibility(4);
                        break;
                    } else {
                        efcVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                yhc yhcVar = (yhc) obj;
                AnimatorSet animatorSet2 = yhcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        yhcVar.k1.setVisibility(4);
                    }
                    yhcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                njc njcVar = (njc) obj;
                AnimatorSet animatorSet3 = njcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        njcVar.n1.setVisibility(4);
                    }
                    njcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                cuc cucVar = (cuc) obj;
                cucVar.w = null;
                if (z) {
                    TextView[] textViewArr = cucVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!cucVar.H && (drawable = (drawableArr = cucVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                cucVar.H = false;
                if (!cucVar.P) {
                    cucVar.n = cucVar.r;
                }
                cucVar.s = 0.0f;
                cucVar.invalidate();
                break;
            case 16:
                f3d f3dVar = (f3d) obj;
                AnimatorSet animatorSet4 = f3dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    f3dVar.f = null;
                    if (!z) {
                        f3dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                k5d k5dVar = (k5d) obj;
                wt0 wt0Var = k5dVar.W;
                if (!k5dVar.U) {
                    wt0Var.setVisibility(8);
                    wt0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                k5dVar.V = f;
                wt0Var.setAlpha(f);
                k5dVar.invalidate();
                if (k5dVar.U) {
                    wt0Var.requestFocus();
                    pl.G3(wt0Var);
                    break;
                } else {
                    wt0Var.clearFocus();
                    pl.v1(wt0Var);
                    break;
                }
            default:
                ju juVar = (ju) obj;
                wt0 wt0Var2 = juVar.c0;
                if (!juVar.a0) {
                    wt0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                juVar.b0 = f;
                wt0Var2.setAlpha(f);
                juVar.j(juVar.b0);
                juVar.S.setTranslationX(pl.M(56.0f) * juVar.b0);
                juVar.P.setTranslationX(pl.M(112.0f) * juVar.b0);
                juVar.invalidate();
                break;
        }
    }
}
