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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b4a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ b4a(byte b, Object obj, boolean z) {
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
                ((mea) obj).n = null;
                break;
            case 2:
                ((zla) obj).R1 = null;
                break;
            case 12:
                rac racVar = (rac) obj;
                AnimatorSet animatorSet = racVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    racVar.J = null;
                    break;
                }
                break;
            case 13:
                ldc ldcVar = (ldc) obj;
                AnimatorSet animatorSet2 = ldcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ldcVar.n1 = null;
                    break;
                }
                break;
            case 14:
                zec zecVar = (zec) obj;
                AnimatorSet animatorSet3 = zecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    zecVar.s1 = null;
                    break;
                }
                break;
            case 16:
                iyc iycVar = (iyc) obj;
                AnimatorSet animatorSet4 = iycVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    iycVar.f = null;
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
        pd5 pd5Var;
        Drawable[] drawableArr;
        Drawable drawable;
        float f;
        byte b = this.a;
        byte b2 = 4;
        boolean z = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                c4a c4aVar = (c4a) obj;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c4aVar.w;
                float f2 = z ? 1.0f : 0.0f;
                c4aVar.M = f2;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(f2);
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(r53.g.getInterpolation(c4aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = hm.s(c4aVar.M, i, itemsCount, 4.0f);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setTranslationY((1.0f - s) * hm.L(-12.0f));
                    actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i).setAlpha(s);
                }
                c4aVar.O = null;
                break;
            case 1:
                mea meaVar = (mea) obj;
                if (meaVar.n != null && (pd5Var = meaVar.r) != null) {
                    if (!z) {
                        pd5Var.setVisibility(4);
                    }
                    meaVar.n = null;
                    break;
                }
                break;
            case 2:
                zla zlaVar = (zla) obj;
                if (zlaVar.R1 != null) {
                    zlaVar.R1 = null;
                    if (!z) {
                        zlaVar.E0.setVisibility(4);
                        break;
                    }
                }
                break;
            case 3:
                dma dmaVar = (dma) obj;
                ValueAnimator valueAnimator = dmaVar.B0;
                if (valueAnimator != null && valueAnimator.equals(animator)) {
                    dmaVar.C0 = z ? 1.0f : 0.0f;
                    dmaVar.B0 = null;
                    break;
                }
                break;
            case 4:
                pcb pcbVar = (pcb) obj;
                if (z) {
                    pcbVar.setVisibility(8);
                }
                pcbVar.c = null;
                break;
            case 5:
                seb sebVar = (seb) obj;
                if (!z) {
                    sebVar.W0.setVisibility(8);
                }
                sebVar.g2 = null;
                break;
            case 6:
                lfb lfbVar = (lfb) obj;
                lfbVar.J0.e();
                lfbVar.f0 = z ? lfbVar.x.c : 0.0f;
                x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                lfbVar.w.invalidate();
                lfbVar.v1 = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                cub cubVar = (cub) obj;
                cubVar.N = z ? 1.0f : 0.0f;
                cubVar.invalidate();
                break;
            case 8:
                ((lwb) obj).E = z ? 1.0f : 0.0f;
                break;
            case 9:
                m4c m4cVar = (m4c) obj;
                long j = m4cVar.f;
                if (m4cVar.e0 == animator) {
                    m4cVar.V = z ? 1.0f : 0.0f;
                    m4cVar.m();
                    m4cVar.W = false;
                    ImageView imageView = m4cVar.I;
                    boolean z2 = m4cVar.T;
                    int i2 = R.drawable.menu_sidebar_top;
                    imageView.setImageResource(z2 ? R.drawable.menu_sidebar_top : R.drawable.menu_sidebar_bottom);
                    ImageView imageView2 = m4cVar.H;
                    if (!m4cVar.T) {
                        i2 = R.drawable.menu_sidebar_left;
                    }
                    imageView2.setImageResource(i2);
                    m4cVar.e0 = null;
                    ye7.t1(m4cVar.e).Y3.edit().putBoolean(ow6.n(j, "topicssidetabs"), m4cVar.U).putBoolean(ow6.n(j, "topicssidetabsb"), m4cVar.T).apply();
                    Boolean bool = m4cVar.d0;
                    if (bool != null && z != bool.booleanValue()) {
                        boolean booleanValue = m4cVar.d0.booleanValue();
                        m4cVar.d0 = null;
                        m4cVar.a(booleanValue);
                    }
                    hm.c3(new l0c(this, b2));
                    break;
                }
                break;
            case 10:
                h4c h4cVar = (h4c) obj;
                h4cVar.G = z ? 1.0f : 0.0f;
                h4cVar.h();
                break;
            case 11:
                l4c l4cVar = (l4c) obj;
                l4cVar.V = z ? 1.0f : 0.0f;
                l4cVar.h();
                l4cVar.g();
                break;
            case 12:
                rac racVar = (rac) obj;
                AnimatorSet animatorSet = racVar.J;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (z) {
                        racVar.e.setVisibility(4);
                        break;
                    } else {
                        racVar.b.setVisibility(4);
                        break;
                    }
                }
                break;
            case 13:
                ldc ldcVar = (ldc) obj;
                AnimatorSet animatorSet2 = ldcVar.n1;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        ldcVar.o1.setVisibility(4);
                    }
                    ldcVar.n1 = null;
                    break;
                }
                break;
            case 14:
                zec zecVar = (zec) obj;
                AnimatorSet animatorSet3 = zecVar.s1;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    if (!z) {
                        zecVar.r1.setVisibility(4);
                    }
                    zecVar.s1 = null;
                    break;
                }
                break;
            case 15:
                npc npcVar = (npc) obj;
                npcVar.w = null;
                if (z) {
                    TextView[] textViewArr = npcVar.h;
                    TextView textView = textViewArr[0];
                    textViewArr[0] = textViewArr[1];
                    textViewArr[1] = textView;
                    textView.setVisibility(8);
                }
                if (!npcVar.H && (drawable = (drawableArr = npcVar.e)[1]) != null) {
                    drawableArr[0] = drawable;
                    drawableArr[1] = null;
                }
                npcVar.H = false;
                if (!npcVar.P) {
                    npcVar.n = npcVar.r;
                }
                npcVar.s = 0.0f;
                npcVar.invalidate();
                break;
            case 16:
                iyc iycVar = (iyc) obj;
                AnimatorSet animatorSet4 = iycVar.f;
                if (animatorSet4 != null && animatorSet4.equals(animator)) {
                    iycVar.f = null;
                    if (!z) {
                        iycVar.setBackgroundColor(0);
                        break;
                    }
                }
                break;
            case 17:
                l0d l0dVar = (l0d) obj;
                wc wcVar = l0dVar.W;
                if (!l0dVar.U) {
                    wcVar.setVisibility(8);
                    wcVar.setText("");
                }
                f = z ? 1.0f : 0.0f;
                l0dVar.V = f;
                wcVar.setAlpha(f);
                l0dVar.invalidate();
                if (l0dVar.U) {
                    wcVar.requestFocus();
                    hm.E3(wcVar);
                    break;
                } else {
                    wcVar.clearFocus();
                    hm.t1(wcVar);
                    break;
                }
            default:
                wu wuVar = (wu) obj;
                wc wcVar2 = wuVar.c0;
                if (!wuVar.a0) {
                    wcVar2.setVisibility(8);
                }
                f = z ? 1.0f : 0.0f;
                wuVar.b0 = f;
                wcVar2.setAlpha(f);
                wuVar.j(wuVar.b0);
                wuVar.S.setTranslationX(hm.L(56.0f) * wuVar.b0);
                wuVar.P.setTranslationX(hm.L(112.0f) * wuVar.b0);
                wuVar.invalidate();
                break;
        }
    }
}
