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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s6a(byte b, Object obj, boolean z) {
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
                ((fha) obj).n = null;
                break;
            case 2:
                ((toa) obj).R1 = null;
                break;
            case 12:
                odc odcVar = (odc) obj;
                AnimatorSet animatorSet = odcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    odcVar.J = null;
                    break;
                }
                break;
            case 13:
                igc igcVar = (igc) obj;
                AnimatorSet animatorSet2 = igcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    igcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                xhc xhcVar = (xhc) obj;
                AnimatorSet animatorSet3 = xhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    xhcVar.o1 = null;
                    break;
                }
                break;
            case 16:
                o1d o1dVar = (o1d) obj;
                AnimatorSet animatorSet4 = o1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    o1dVar.f = null;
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
        pf5 pf5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                t6a t6aVar = (t6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t6aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                t6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(t6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = ol.s(t6aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * ol.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                t6aVar.O = null;
                break;
            case 1:
                fha fhaVar = (fha) obj;
                if (fhaVar.n != null && (pf5Var = fhaVar.r) != null) {
                    if (!z) {
                        pf5Var.setVisibility(4);
                    }
                    fhaVar.n = null;
                    break;
                }
                break;
            case 2:
                toa toaVar = (toa) obj;
                if (toaVar.R1 != null) {
                    toaVar.R1 = null;
                    if (!z) {
                        toaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                xoa xoaVar = (xoa) obj;
                ValueAnimator valueAnimator = xoaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    xoaVar.C0 = z ? 1.0f : 0.0f;
                    xoaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                kfb kfbVar = (kfb) obj;
                if (z) {
                    kfbVar.setVisibility(8);
                }
                kfbVar.c = null;
                break;
            case 5:
                nhb nhbVar = (nhb) obj;
                if (!z) {
                    nhbVar.W0.setVisibility(8);
                }
                nhbVar.g2 = null;
                break;
            case 6:
                gib gibVar = (gib) obj;
                gibVar.J0.e();
                gibVar.f0 = z ? gibVar.x.c : 0.0f;
                nb8 currentPeerView = gibVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                gibVar.w.invalidate();
                gibVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                wwb wwbVar = (wwb) obj;
                wwbVar.N = z ? 1.0f : 0.0f;
                wwbVar.invalidate();
                break;
            case 8:
                ((izb) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                i7c i7cVar = (i7c) obj;
                long j = i7cVar.f;
                if (i7cVar.e0 == animator) {
                    i7cVar.V = z ? 1.0f : 0.0f;
                    i7cVar.m();
                    i7cVar.W = false;
                    ImageView imageView = i7cVar.I;
                    boolean z2 = i7cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = i7cVar.H;
                    if (!i7cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    i7cVar.e0 = null;
                    yg7.s1(i7cVar.e).Y3.edit().putBoolean(my6.n(j, "topicssidetabs"), i7cVar.U).putBoolean(my6.n(j, "topicssidetabsb"), i7cVar.T).apply();
                    Boolean bool = i7cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = i7cVar.d0.booleanValue();
                        i7cVar.d0 = null;
                        i7cVar.a(booleanValue);
                    }
                    ol.d3(new cyb(this, (byte) 5));
                    break;
                }
                break;
            case 10:
                d7c d7cVar = (d7c) obj;
                d7cVar.G = z ? 1.0f : 0.0f;
                d7cVar.h();
                break;
            case 11:
                h7c h7cVar = (h7c) obj;
                h7cVar.V = z ? 1.0f : 0.0f;
                h7cVar.h();
                h7cVar.g();
                break;
            case 12:
                odc odcVar = (odc) obj;
                AnimatorSet animatorSet = odcVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        odcVar.e.setVisibility(4);
                        break;
                    } else {
                        odcVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                igc igcVar = (igc) obj;
                AnimatorSet animatorSet2 = igcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        igcVar.k1.setVisibility(4);
                    }
                    igcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                xhc xhcVar = (xhc) obj;
                AnimatorSet animatorSet3 = xhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        xhcVar.n1.setVisibility(4);
                    }
                    xhcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                msc mscVar = (msc) obj;
                mscVar.w = null;
                if (z) {
                    TextView[] textViewArr = mscVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!mscVar.H && (drawable = (drawableArr = mscVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                mscVar.H = false;
                if (!mscVar.P) {
                    mscVar.n = mscVar.r;
                }
                mscVar.s = 0.0f;
                mscVar.invalidate();
                break;
            case 16:
                o1d o1dVar = (o1d) obj;
                AnimatorSet animatorSet4 = o1dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    o1dVar.f = null;
                    if (!z) {
                        o1dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                t3d t3dVar = (t3d) obj;
                vt0 vt0Var = t3dVar.W;
                if (!t3dVar.U) {
                    vt0Var.setVisibility(8);
                    vt0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                t3dVar.V = f;
                vt0Var.setAlpha(f);
                t3dVar.invalidate();
                if (t3dVar.U) {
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
