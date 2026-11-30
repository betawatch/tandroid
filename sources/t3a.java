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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t3a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ t3a(byte b, Object obj, boolean z) {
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
                ((gea) obj).n = null;
                break;
            case 2:
                ((sla) obj).R1 = null;
                break;
            case 12:
                gac gacVar = (gac) obj;
                AnimatorSet animatorSet = gacVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    gacVar.J = null;
                    break;
                }
                break;
            case 13:
                adc adcVar = (adc) obj;
                AnimatorSet animatorSet2 = adcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    adcVar.n1 = null;
                    break;
                }
                break;
            case 14:
                oec oecVar = (oec) obj;
                AnimatorSet animatorSet3 = oecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    oecVar.s1 = null;
                    break;
                }
                break;
            case 16:
                yxc yxcVar = (yxc) obj;
                AnimatorSet animatorSet4 = yxcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yxcVar.f = null;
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
        tc5 tc5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                u3a u3aVar = (u3a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u3aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                u3aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t43.g.getInterpolation(u3aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = gl.s(u3aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                u3aVar.O = null;
                break;
            case 1:
                gea geaVar = (gea) obj;
                if (geaVar.n != null && (tc5Var = geaVar.r) != null) {
                    if (!z) {
                        tc5Var.setVisibility(4);
                    }
                    geaVar.n = null;
                    break;
                }
                break;
            case 2:
                sla slaVar = (sla) obj;
                if (slaVar.R1 != null) {
                    slaVar.R1 = null;
                    if (!z) {
                        slaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                vla vlaVar = (vla) obj;
                ValueAnimator valueAnimator = vlaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    vlaVar.C0 = z ? 1.0f : 0.0f;
                    vlaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                hcb hcbVar = (hcb) obj;
                if (z) {
                    hcbVar.setVisibility(8);
                }
                hcbVar.c = null;
                break;
            case 5:
                jeb jebVar = (jeb) obj;
                if (!z) {
                    jebVar.W0.setVisibility(8);
                }
                jebVar.g2 = null;
                break;
            case 6:
                cfb cfbVar = (cfb) obj;
                cfbVar.J0.e();
                cfbVar.f0 = z ? cfbVar.x.c : 0.0f;
                m88 currentPeerView = cfbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                cfbVar.w.invalidate();
                cfbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                ptb ptbVar = (ptb) obj;
                ptbVar.N = z ? 1.0f : 0.0f;
                ptbVar.invalidate();
                break;
            case 8:
                ((bwb) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                c4c c4cVar = (c4c) obj;
                long j = c4cVar.f;
                if (c4cVar.e0 == animator) {
                    c4cVar.V = z ? 1.0f : 0.0f;
                    c4cVar.m();
                    c4cVar.W = false;
                    ImageView imageView = c4cVar.I;
                    boolean z2 = c4cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = c4cVar.H;
                    if (!c4cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    c4cVar.e0 = null;
                    ce7.s1(c4cVar.e).Y3.edit().putBoolean(uv6.n(j, "topicssidetabs"), c4cVar.U).putBoolean(uv6.n(j, "topicssidetabsb"), c4cVar.T).apply();
                    Boolean bool = c4cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = c4cVar.d0.booleanValue();
                        c4cVar.d0 = null;
                        c4cVar.a(booleanValue);
                    }
                    gl.d3(new l1c(this, (byte) 2));
                    break;
                }
                break;
            case 10:
                x3c x3cVar = (x3c) obj;
                x3cVar.G = z ? 1.0f : 0.0f;
                x3cVar.h();
                break;
            case 11:
                b4c b4cVar = (b4c) obj;
                b4cVar.V = z ? 1.0f : 0.0f;
                b4cVar.h();
                b4cVar.g();
                break;
            case 12:
                gac gacVar = (gac) obj;
                AnimatorSet animatorSet = gacVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        gacVar.e.setVisibility(4);
                        break;
                    } else {
                        gacVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                adc adcVar = (adc) obj;
                AnimatorSet animatorSet2 = adcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        adcVar.o1.setVisibility(4);
                    }
                    adcVar.n1 = null;
                    break;
                }
                break;
            case 14:
                oec oecVar = (oec) obj;
                AnimatorSet animatorSet3 = oecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        oecVar.r1.setVisibility(4);
                    }
                    oecVar.s1 = null;
                    break;
                }
                break;
            case 15:
                dpc dpcVar = (dpc) obj;
                dpcVar.w = null;
                if (z) {
                    TextView[] textViewArr = dpcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!dpcVar.H && (drawable = (drawableArr = dpcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                dpcVar.H = false;
                if (!dpcVar.P) {
                    dpcVar.n = dpcVar.r;
                }
                dpcVar.s = 0.0f;
                dpcVar.invalidate();
                break;
            case 16:
                yxc yxcVar = (yxc) obj;
                AnimatorSet animatorSet4 = yxcVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    yxcVar.f = null;
                    if (!z) {
                        yxcVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                a0d a0dVar = (a0d) obj;
                xs0 xs0Var = a0dVar.W;
                if (!a0dVar.U) {
                    xs0Var.setVisibility(8);
                    xs0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                a0dVar.V = f;
                xs0Var.setAlpha(f);
                a0dVar.invalidate();
                if (a0dVar.U) {
                    xs0Var.requestFocus();
                    gl.F3(xs0Var);
                    break;
                } else {
                    xs0Var.clearFocus();
                    gl.u1(xs0Var);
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
                wtVar.S.setTranslationX(gl.M(56.0f) * wtVar.b0);
                wtVar.P.setTranslationX(gl.M(112.0f) * wtVar.b0);
                wtVar.invalidate();
                break;
        }
    }
}
