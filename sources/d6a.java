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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d6a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ d6a(byte b, Object obj, boolean z) {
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
                ((rga) obj).n = null;
                break;
            case 2:
                ((foa) obj).R1 = null;
                break;
            case 12:
                ucc uccVar = (ucc) obj;
                AnimatorSet animatorSet = uccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    uccVar.J = null;
                    break;
                }
                break;
            case 13:
                ofc ofcVar = (ofc) obj;
                AnimatorSet animatorSet2 = ofcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ofcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                dhc dhcVar = (dhc) obj;
                AnimatorSet animatorSet3 = dhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    dhcVar.o1 = null;
                    break;
                }
                break;
            case 16:
                u0d u0dVar = (u0d) obj;
                AnimatorSet animatorSet4 = u0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    u0dVar.f = null;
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
        ve5 ve5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                e6a e6aVar = (e6a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = e6aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                e6aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(q53.g.getInterpolation(e6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = gl.s(e6aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                e6aVar.O = null;
                break;
            case 1:
                rga rgaVar = (rga) obj;
                if (rgaVar.n != null && (ve5Var = rgaVar.r) != null) {
                    if (!z) {
                        ve5Var.setVisibility(4);
                    }
                    rgaVar.n = null;
                    break;
                }
                break;
            case 2:
                foa foaVar = (foa) obj;
                if (foaVar.R1 != null) {
                    foaVar.R1 = null;
                    if (!z) {
                        foaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                joa joaVar = (joa) obj;
                ValueAnimator valueAnimator = joaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    joaVar.C0 = z ? 1.0f : 0.0f;
                    joaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                seb sebVar = (seb) obj;
                if (z) {
                    sebVar.setVisibility(8);
                }
                sebVar.c = null;
                break;
            case 5:
                vgb vgbVar = (vgb) obj;
                if (!z) {
                    vgbVar.W0.setVisibility(8);
                }
                vgbVar.g2 = null;
                break;
            case 6:
                ohb ohbVar = (ohb) obj;
                ohbVar.J0.e();
                ohbVar.f0 = z ? ohbVar.x.c : 0.0f;
                ya8 currentPeerView = ohbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                ohbVar.w.invalidate();
                ohbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                ewb ewbVar = (ewb) obj;
                ewbVar.N = z ? 1.0f : 0.0f;
                ewbVar.invalidate();
                break;
            case 8:
                ((qyb) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                q6c q6cVar = (q6c) obj;
                long j = q6cVar.f;
                if (q6cVar.e0 == animator) {
                    q6cVar.V = z ? 1.0f : 0.0f;
                    q6cVar.m();
                    q6cVar.W = false;
                    ImageView imageView = q6cVar.I;
                    boolean z2 = q6cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = q6cVar.H;
                    if (!q6cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    q6cVar.e0 = null;
                    fg7.s1(q6cVar.e).Y3.edit().putBoolean(rw6.n(j, "topicssidetabs"), q6cVar.U).putBoolean(rw6.n(j, "topicssidetabsb"), q6cVar.T).apply();
                    Boolean bool = q6cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = q6cVar.d0.booleanValue();
                        q6cVar.d0 = null;
                        q6cVar.a(booleanValue);
                    }
                    gl.d3(new hxb(this, (byte) 7));
                    break;
                }
                break;
            case 10:
                l6c l6cVar = (l6c) obj;
                l6cVar.G = z ? 1.0f : 0.0f;
                l6cVar.h();
                break;
            case 11:
                p6c p6cVar = (p6c) obj;
                p6cVar.V = z ? 1.0f : 0.0f;
                p6cVar.h();
                p6cVar.g();
                break;
            case 12:
                ucc uccVar = (ucc) obj;
                AnimatorSet animatorSet = uccVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        uccVar.e.setVisibility(4);
                        break;
                    } else {
                        uccVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                ofc ofcVar = (ofc) obj;
                AnimatorSet animatorSet2 = ofcVar.j1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ofcVar.k1.setVisibility(4);
                    }
                    ofcVar.j1 = null;
                    break;
                }
                break;
            case 14:
                dhc dhcVar = (dhc) obj;
                AnimatorSet animatorSet3 = dhcVar.o1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        dhcVar.n1.setVisibility(4);
                    }
                    dhcVar.o1 = null;
                    break;
                }
                break;
            case 15:
                src srcVar = (src) obj;
                srcVar.w = null;
                if (z) {
                    TextView[] textViewArr = srcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!srcVar.H && (drawable = (drawableArr = srcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                srcVar.H = false;
                if (!srcVar.P) {
                    srcVar.n = srcVar.r;
                }
                srcVar.s = 0.0f;
                srcVar.invalidate();
                break;
            case 16:
                u0d u0dVar = (u0d) obj;
                AnimatorSet animatorSet4 = u0dVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    u0dVar.f = null;
                    if (!z) {
                        u0dVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                v2d v2dVar = (v2d) obj;
                jt0 jt0Var = v2dVar.W;
                if (!v2dVar.U) {
                    jt0Var.setVisibility(8);
                    jt0Var.setText("");
                }
                f = z ? 1.0f : 0.0f;
                v2dVar.V = f;
                jt0Var.setAlpha(f);
                v2dVar.invalidate();
                if (v2dVar.U) {
                    jt0Var.requestFocus();
                    gl.F3(jt0Var);
                    break;
                } else {
                    jt0Var.clearFocus();
                    gl.u1(jt0Var);
                    break;
                }
            default:
                vt vtVar = (vt) obj;
                jt0 jt0Var2 = vtVar.c0;
                if (!vtVar.a0) {
                    jt0Var2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                vtVar.b0 = f;
                jt0Var2.setAlpha(f);
                vtVar.j(vtVar.b0);
                vtVar.S.setTranslationX(gl.M(56.0f) * vtVar.b0);
                vtVar.P.setTranslationX(gl.M(112.0f) * vtVar.b0);
                vtVar.invalidate();
                break;
        }
    }
}
