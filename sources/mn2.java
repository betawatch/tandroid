// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mn2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        ut1 ut1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nn2 nn2Var = (nn2) obj;
                nn2Var.h = 1.0f;
                nn2Var.invalidate();
                break;
            case 1:
                oy2 oy2Var = (oy2) obj;
                oy2Var.l = 1.0f;
                oy2Var.o = null;
                oy2Var.p = null;
                oy2Var.q = null;
                View view = oy2Var.G;
                if (view != null) {
                    if (oy2Var.h == 0 && oy2Var.F) {
                        view.setVisibility(8);
                    }
                    oy2Var.G.invalidate();
                }
                oy2Var.c = -1;
                break;
            case 2:
                ((CropAreaView) obj).d0 = null;
                break;
            case 3:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 4:
                AnimatorSet[] animatorSetArr2 = ((z63) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 5:
                lg3 lg3Var = (lg3) obj;
                ng3 ng3Var = lg3Var.n;
                ng3Var.h = null;
                boolean z = ng3Var.s;
                mg3[] mg3VarArr = ng3Var.f;
                if (z) {
                    mg3VarArr[1].setVisibility(8);
                } else {
                    mg3 mg3Var = mg3VarArr[0];
                    mg3VarArr[0] = mg3VarArr[1];
                    mg3VarArr[1] = mg3Var;
                    mg3Var.setVisibility(8);
                    ng3Var.x = ng3Var.f[0].f == ng3Var.e.getFirstTabId();
                    ng3Var.e.i(1.0f, ng3Var.f[0].f);
                }
                ng3Var.n = false;
                lg3Var.c = false;
                lg3Var.b = false;
                aVar = ((e) ng3Var).actionBar;
                aVar.setEnabled(true);
                ng3Var.e.setEnabled(true);
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((ah3) obj).P.p = false;
                break;
            case 7:
                gi3 gi3Var = (gi3) obj;
                gi3Var.M.Z4(gi3Var.L, 0.0f);
                break;
            case 8:
                gk3 gk3Var = (gk3) obj;
                boolean z2 = gk3Var.H0;
                gk3Var.I0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    gk3Var.F0.setVisibility(8);
                }
                View view2 = gk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 9:
                gk3 gk3Var2 = ((zj3) obj).u0;
                gk3Var2.i3 = null;
                if (!gk3Var2.m3) {
                    fk3[] fk3VarArr = gk3Var2.f0;
                    fk3 fk3Var = fk3VarArr[0];
                    fk3 fk3Var2 = fk3VarArr[1];
                    fk3VarArr[0] = fk3Var2;
                    fk3VarArr[1] = fk3Var;
                    gk3Var2.A0.j(1.0f, fk3Var2.h);
                    gk3Var2.o5(false);
                    gk3Var2.E5(-1, true);
                    gk3Var2.f0[0].d.getClass();
                    gk3Var2.f0[1].d.getClass();
                }
                gk3Var2.f0[1].setVisibility(8);
                gk3Var2.i5(true);
                gk3Var2.j3 = false;
                gk3Var2.p3 = false;
                aVar2 = ((e) gk3Var2).actionBar;
                aVar2.setEnabled(true);
                gk3Var2.A0.setEnabled(true);
                gk3Var2.L2(gk3Var2.f0[0]);
                break;
            case 10:
                super.onAnimationEnd(animator);
                ((ck3) obj).setScrollEnabled(true);
                break;
            case 11:
                lm3 lm3Var = (lm3) ((km3) obj).b;
                int i = lm3.L;
                lm3Var.c();
                break;
            case 12:
                lm3 lm3Var2 = (lm3) obj;
                lm3Var2.d = null;
                lm3Var2.e();
                break;
            case 13:
                on3 on3Var = (on3) obj;
                if (on3Var.G0 <= 0.0f && (ut1Var = on3Var.F0) != null && on3Var.H0 == animator) {
                    ut1Var.t0(on3Var.I0);
                    on3Var.F0 = null;
                    break;
                }
                break;
            case 14:
                vu3 vu3Var = (vu3) obj;
                vu3Var.P = false;
                vu3Var.d.setTranslationY(0.0f);
                vu3Var.d.setAlpha(0.0f);
                vu3Var.c(0.0f);
                vu3Var.S = 0.0f;
                vu3Var.j();
                break;
            case 15:
                ((rv3) obj).a.I1 = false;
                break;
            case 16:
                super.onAnimationEnd(animator);
                ((qy3) obj).d = null;
                break;
            case 17:
                ((a34) obj).a0 = null;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((j24) obj).n = null;
                break;
            case 19:
                s34 s34Var = (s34) obj;
                if (s34Var.w == animator) {
                    s34Var.w = null;
                    break;
                }
                break;
            case 20:
                cf4 cf4Var = (cf4) obj;
                FrameLayout frameLayout = cf4Var.b;
                b81 b81Var = (b81) cf4Var.c;
                if (b81Var.getParent() != null) {
                    frameLayout.removeView(b81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) cf4Var.d);
                break;
            case 21:
                ((gh4) obj).a();
                break;
            case 22:
                oo4 oo4Var = (oo4) obj;
                oo4Var.w = 1.0f;
                oo4Var.invalidate();
                break;
            case 23:
                super.onAnimationEnd(animator);
                ku4 ku4Var = ((fu4) obj).b;
                ku4Var.b.d = 0.0f;
                ku4Var.e0 = null;
                ku4Var.j(ku4Var.M);
                break;
            case 24:
                cv4 cv4Var = (cv4) ((cm0) obj).c;
                cv4Var.G.setVisibility(8);
                cv4Var.d.setVisibility(8);
                break;
            case 25:
                ((wx4) obj).b.v1.setVisibility(8);
                break;
            case 26:
                lb5 lb5Var = ((pa5) obj).o;
                lb5 lb5Var2 = lb5.s5;
                lb5Var.S0();
                lb5Var.b.invalidate();
                lb5Var.J1.invalidate();
                if (lb5Var.l2) {
                    lb5Var.l2 = false;
                    lb5Var.E0(true);
                    break;
                }
                break;
            case 27:
                super.onAnimationEnd(animator);
                bb5 bb5Var = (bb5) obj;
                bb5Var.G = null;
                lb5 lb5Var3 = bb5Var.L;
                lb5Var3.J1.invalidate();
                lb5Var3.T3.invalidate();
                lb5Var3.b.invalidate();
                lb5Var3.G1();
                bb5Var.H.clear();
                bb5Var.I.clear();
                break;
            case 28:
                mc5 mc5Var = ((ic5) obj).t0;
                if (mc5Var.x0.getParent() != null) {
                    mc5Var.a.removeView(mc5Var.x0);
                    break;
                }
                break;
            default:
                bd5 bd5Var = (bd5) obj;
                bd5Var.s = null;
                bd5Var.r = 1.0f;
                bd5Var.a();
                bd5Var.d();
                break;
        }
    }
}
