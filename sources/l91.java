// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.r;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class l91 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public l91(y42 y42Var, ni9 ni9Var) {
        this.a = (byte) 28;
        this.b = y42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 18:
                ((w62) this.b).a.d0 = null;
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
                ((wb1) obj).x = null;
                break;
            case 2:
                ad1 ad1Var = ((uc1) obj).h0;
                if (ad1Var.g0 == animator) {
                    ad1Var.g0 = null;
                    ad1Var.f.getEditText().setScrollY(ad1Var.c0);
                    break;
                }
                break;
            case 3:
                fh1 fh1Var = (fh1) ((y) obj).b;
                if (animator.equals(fh1Var.S)) {
                    fh1Var.S = null;
                    break;
                }
                break;
            case 4:
                fh1 fh1Var2 = (fh1) obj;
                if (animator.equals(fh1Var2.S)) {
                    fh1Var2.S = null;
                    break;
                }
                break;
            case 5:
                ((ci1) obj).I.setVisibility(8);
                break;
            case 6:
                fj1 fj1Var = (fj1) obj;
                pi1 pi1Var = fj1Var.n0;
                if (pi1Var != null) {
                    if (pi1Var.getParent() != null) {
                        ((ViewGroup) fj1Var.n0.getParent()).removeView(fj1Var.n0);
                    }
                    fj1Var.n0 = null;
                }
                fj1Var.p0 = null;
                super.onAnimationEnd(animator);
                break;
            case 7:
                jq1 jq1Var = (jq1) obj;
                if (jq1Var.a) {
                    jq1Var.d.setTranslationY(0.0f);
                }
                if (jq1Var.b) {
                    jq1Var.e.setTranslationY(0.0f);
                }
                if (jq1Var.f) {
                    jq1Var.h.setTranslationY(0.0f);
                }
                mf0 mf0Var = jq1Var.c;
                if (mf0Var != null) {
                    mf0Var.setTranslationY(0.0f);
                }
                jq1Var.n.X2[1] = null;
                break;
            case 8:
                ps1 ps1Var = (ps1) obj;
                ps1Var.setAnimatedTop(0);
                View view = ps1Var.v2;
                if (view != null && view.getVisibility() == 0) {
                    ps1Var.v2.setTranslationY(((1.0f - ps1Var.getTopViewEnterProgress()) * ps1Var.v2.getLayoutParams().height) + ps1Var.I2);
                }
                ps1Var.Z7.Q9 = null;
                break;
            case 9:
                gu1 gu1Var = (gu1) ((v5) obj).c;
                r rVar = gu1Var.c.R.r3;
                if (rVar != null) {
                    rVar.setIsMessageTransition(false);
                    gu1Var.c.R.r3.m();
                    gu1Var.c.R.r3.setVisibility(4);
                    break;
                }
                break;
            case 10:
                gu1 gu1Var2 = (gu1) obj;
                iu1 iu1Var = gu1Var2.c;
                ArrayList arrayList = iu1Var.R.G6;
                yd2 yd2Var = gu1Var2.b;
                arrayList.remove(yd2Var);
                View view2 = iu1Var.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    iu1Var.R.B0.invalidate();
                }
                yd2Var.setAlpha(1.0f);
                yd2Var.getTransitionParams().y0 = false;
                break;
            case 11:
                ((xy1) obj).f.c0.setVisibility(8);
                break;
            case 12:
                ((b02) obj).g0 = 1.0f;
                break;
            case 13:
                ((u22) ((s12) obj).d).A0.setVisibility(8);
                break;
            case 14:
                ((v12) obj).d.B0.setVisibility(8);
                break;
            case 15:
                ((p32) obj).T.setVisibility(8);
                break;
            case 16:
                super.onAnimationEnd(animator);
                b52 b52Var = (b52) obj;
                b52Var.L.setVisibility(8);
                b52Var.o();
                b52Var.J = (byte) 0;
                p42 p42Var = b52Var.K;
                p42Var.setAlpha(1.0f);
                p42Var.setScaleX(1.0f);
                p42Var.setScaleY(1.0f);
                p42Var.setTranslationX(0.0f);
                p42Var.invalidate();
                break;
            case 17:
                b52 b52Var2 = ((a52) obj).Y;
                if (b52Var2.T.getTag() == null) {
                    b52Var2.T.setVisibility(4);
                }
                b52Var2.U = null;
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w62) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.d0)) {
                    chatAttachAlertPhotoLayout.o0 = true;
                    chatAttachAlertPhotoLayout.d0 = null;
                    break;
                }
                break;
            case 19:
                p72 p72Var = (p72) obj;
                q72 q72Var = p72Var.Q;
                q72Var.V = null;
                q72Var.W = false;
                p72Var.invalidate();
                break;
            case 20:
                n72 n72Var = (n72) obj;
                n72Var.b.R = true;
                n72Var.O.z.invalidate();
                break;
            case 21:
                l92 l92Var = (l92) obj;
                if (l92Var.c0 == animator) {
                    l92Var.c0 = null;
                    l92Var.a0 = false;
                    l92Var.setListTopProgress(1.0f);
                    break;
                }
                break;
            case 22:
                ((qa2) obj).w.setVisibility(4);
                break;
            case 23:
                zb7 zb7Var = (zb7) obj;
                zb7Var.j = false;
                zb7Var.i = false;
                break;
            case 24:
                hf2 hf2Var = (hf2) obj;
                hf2Var.M = 0.0f;
                hf2Var.L = 1.0f;
                yr1 yr1Var = hf2Var.b0;
                if (yr1Var != null) {
                    yr1Var.invalidate();
                }
                hf2Var.U.invalidate();
                ep1 ep1Var = hf2Var.Z;
                if (ep1Var != null) {
                    ep1Var.run();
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
                q3c q3cVar = vg2Var.G1;
                if (q3cVar != null) {
                    if (q3cVar.getParent() != null) {
                        ((ViewGroup) vg2Var.G1.getParent()).removeView(vg2Var.G1);
                    }
                    vg2Var.G1 = null;
                }
                vg2Var.I1 = null;
                super.onAnimationEnd(animator);
                break;
            case 27:
                q3c q3cVar2 = (q3c) obj;
                q3cVar2.c = null;
                q3cVar2.a.setShader(null);
                q3cVar2.n = null;
                q3cVar2.r = null;
                q3cVar2.setImageDrawable(null);
                bm.F2(q3cVar2);
                break;
            case 28:
                y42 y42Var = (y42) obj;
                po4 po4Var = y42Var.b;
                po4Var.setAlpha(1.0f);
                ni9.w0(po4Var);
                ((ji2) y42Var.d).c.removeView(po4Var);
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
                v91 v91Var = (v91) this.b;
                for (int i = 0; i < v91Var.b.getChildCount(); i++) {
                    s91 s91Var = (s91) v91Var.b.getChildAt(i);
                    int i2 = v91Var.Q;
                    int i3 = v91Var.R;
                    int i4 = s91.E;
                    s91Var.c(i2, i3);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }

    public /* synthetic */ l91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
