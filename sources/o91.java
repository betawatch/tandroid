// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o91 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public o91(e52 e52Var, sg9 sg9Var) {
        this.a = (byte) 28;
        this.b = e52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((b72) this.b).a.d0 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((zb1) obj).x = null;
                break;
            case 2:
                dd1 dd1Var = ((xc1) obj).h0;
                if (dd1Var.g0 == animator) {
                    dd1Var.g0 = null;
                    dd1Var.f.getEditText().setScrollY(dd1Var.c0);
                    break;
                }
                break;
            case 3:
                ih1 ih1Var = (ih1) ((y) obj).b;
                if (animator.equals(ih1Var.S)) {
                    ih1Var.S = null;
                    break;
                }
                break;
            case 4:
                ih1 ih1Var2 = (ih1) obj;
                if (animator.equals(ih1Var2.S)) {
                    ih1Var2.S = null;
                    break;
                }
                break;
            case 5:
                ((fi1) obj).I.setVisibility(8);
                break;
            case 6:
                ij1 ij1Var = (ij1) obj;
                si1 si1Var = ij1Var.n0;
                if (si1Var != null) {
                    if (si1Var.getParent() != null) {
                        ((ViewGroup) ij1Var.n0.getParent()).removeView(ij1Var.n0);
                    }
                    ij1Var.n0 = null;
                }
                ij1Var.p0 = null;
                super.onAnimationEnd(animator);
                break;
            case 7:
                lq1 lq1Var = (lq1) obj;
                if (lq1Var.a) {
                    lq1Var.d.setTranslationY(0.0f);
                }
                if (lq1Var.b) {
                    lq1Var.e.setTranslationY(0.0f);
                }
                if (lq1Var.f) {
                    lq1Var.h.setTranslationY(0.0f);
                }
                mf0 mf0Var = lq1Var.c;
                if (mf0Var != null) {
                    mf0Var.setTranslationY(0.0f);
                }
                lq1Var.n.W2[1] = null;
                break;
            case 8:
                ws1 ws1Var = (ws1) obj;
                ws1Var.setAnimatedTop(0);
                View view = ws1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ws1Var.v2.setTranslationY(((1.0f - ws1Var.getTopViewEnterProgress()) * ws1Var.v2.getLayoutParams().height) + ws1Var.I2);
                }
                ws1Var.Y7.O9 = null;
                break;
            case 9:
                nu1 nu1Var = (nu1) ((v5) obj).c;
                r rVar = nu1Var.c.R.q3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    nu1Var.c.R.q3.m();
                    nu1Var.c.R.q3.setVisibility(4);
                    break;
                }
                break;
            case 10:
                nu1 nu1Var2 = (nu1) obj;
                pu1 pu1Var = nu1Var2.c;
                ArrayList arrayList = pu1Var.R.F6;
                yd2 yd2Var = nu1Var2.b;
                arrayList.remove(yd2Var);
                View view2 = pu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    pu1Var.R.A0.invalidate();
                }
                yd2Var.setAlpha(1.0f);
                yd2Var.getTransitionParams().y0 = false;
                break;
            case 11:
                ((ez1) obj).f.c0.setVisibility(8);
                break;
            case 12:
                ((i02) obj).g0 = 1.0f;
                break;
            case 13:
                ((b32) ((z12) obj).d).A0.setVisibility(8);
                break;
            case 14:
                ((c22) obj).d.B0.setVisibility(8);
                break;
            case 15:
                ((w32) obj).T.setVisibility(8);
                break;
            case 16:
                super.onAnimationEnd(animator);
                h52 h52Var = (h52) obj;
                h52Var.L.setVisibility(8);
                h52Var.o();
                h52Var.J = (byte) 0;
                v42 v42Var = h52Var.K;
                v42Var.setAlpha(1.0f);
                v42Var.setScaleX(1.0f);
                v42Var.setScaleY(1.0f);
                v42Var.setTranslationX(0.0f);
                v42Var.invalidate();
                break;
            case 17:
                h52 h52Var2 = ((g52) obj).Y;
                if (h52Var2.T.getTag() == null) {
                    h52Var2.T.setVisibility(4);
                }
                h52Var2.U = null;
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b72) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    break;
                }
                break;
            case 19:
                u72 u72Var = (u72) obj;
                v72 v72Var = u72Var.Q;
                v72Var.V = null;
                v72Var.W = false;
                u72Var.invalidate();
                break;
            case 20:
                s72 s72Var = (s72) obj;
                s72Var.b.R = true;
                s72Var.O.z.invalidate();
                break;
            case 21:
                q92 q92Var = (q92) obj;
                if (q92Var.c0 == animator) {
                    q92Var.c0 = null;
                    q92Var.a0 = false;
                    q92Var.setListTopProgress(1.0f);
                    break;
                }
                break;
            case 22:
                ((ra2) obj).w.setVisibility(4);
                break;
            case 23:
                xa7 xa7Var = (xa7) obj;
                xa7Var.j = false;
                xa7Var.i = false;
                break;
            case 24:
                hf2 hf2Var = (hf2) obj;
                hf2Var.M = 0.0f;
                hf2Var.L = 1.0f;
                es1 es1Var = hf2Var.b0;
                if (es1Var != null) {
                    es1Var.invalidate();
                }
                hf2Var.U.invalidate();
                hp1 hp1Var = hf2Var.Z;
                if (hp1Var != null) {
                    hp1Var.run();
                    hf2Var.Z = null;
                    break;
                }
                break;
            case 25:
                dg2 dg2Var = (dg2) obj;
                dg2Var.setVisibility(8);
                cg2 cg2Var = dg2Var.b;
                if (cg2Var != null) {
                    dg2Var.removeView(cg2Var);
                    dg2Var.b = null;
                }
                dg2Var.e = null;
                break;
            case 26:
                vg2 vg2Var = (vg2) obj;
                g1c g1cVar = vg2Var.G1;
                if (g1cVar != null) {
                    if (g1cVar.getParent() != null) {
                        ((ViewGroup) vg2Var.G1.getParent()).removeView(vg2Var.G1);
                    }
                    vg2Var.G1 = null;
                }
                vg2Var.I1 = null;
                super.onAnimationEnd(animator);
                break;
            case 27:
                g1c g1cVar2 = (g1c) obj;
                g1cVar2.c = null;
                g1cVar2.a.setShader(null);
                g1cVar2.n = null;
                g1cVar2.r = null;
                g1cVar2.setImageDrawable(null);
                bm.E2(g1cVar2);
                break;
            case 28:
                e52 e52Var = (e52) obj;
                ro4 ro4Var = e52Var.b;
                ro4Var.setAlpha(1.0f);
                sg9.w0(ro4Var);
                ((ji2) e52Var.d).c.removeView(ro4Var);
                break;
            case 29:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.H = null;
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                y91 y91Var = (y91) this.b;
                for (int i = 0; i < y91Var.b.getChildCount(); i++) {
                    v91 v91Var = (v91) y91Var.b.getChildAt(i);
                    int i2 = y91Var.Q;
                    int i3 = y91Var.R;
                    int i4 = v91.E;
                    v91Var.c(i2, i3);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ o91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
