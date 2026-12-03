// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ei2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ei2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        tu1 tu1Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.C = null;
                    break;
                }
                break;
            case 1:
                an2 an2Var = (an2) obj;
                an2Var.l = 1.0f;
                bn2 bn2Var = an2Var.p;
                if (bn2Var.n.contains(an2Var)) {
                    an2Var.c.K();
                    zm2 zm2Var = an2Var.d;
                    if (zm2Var != null) {
                        zm2Var.pause();
                        an2Var.d.release(null);
                        an2Var.d = null;
                    }
                    TextureView textureView = an2Var.e;
                    if (textureView != null) {
                        ol.C2(textureView);
                        an2Var.e = null;
                    }
                    an2Var.f = false;
                    bn2Var.n.remove(an2Var);
                }
                bn2Var.invalidate();
                break;
            case 2:
                so2 so2Var = (so2) obj;
                so2Var.h = 1.0f;
                so2Var.invalidate();
                break;
            case 3:
                a03 a03Var = (a03) obj;
                a03Var.l = 1.0f;
                a03Var.o = null;
                a03Var.p = null;
                a03Var.q = null;
                View view = a03Var.G;
                if (view != null) {
                    if (a03Var.h == 0 && a03Var.F) {
                        view.setVisibility(8);
                    }
                    a03Var.G.invalidate();
                }
                a03Var.c = -1;
                break;
            case 4:
                ((CropAreaView) obj).d0 = null;
                break;
            case 5:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 6:
                AnimatorSet[] animatorSetArr2 = ((m83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 7:
                xh3 xh3Var = (xh3) obj;
                zh3 zh3Var = xh3Var.n;
                zh3Var.h = null;
                boolean z = zh3Var.s;
                yh3[] yh3VarArr = zh3Var.f;
                if (z) {
                    yh3VarArr[1].setVisibility(8);
                } else {
                    yh3 yh3Var = yh3VarArr[0];
                    yh3VarArr[0] = yh3VarArr[1];
                    yh3VarArr[1] = yh3Var;
                    yh3Var.setVisibility(8);
                    zh3Var.x = zh3Var.f[0].f == zh3Var.e.getFirstTabId();
                    zh3Var.e.i(1.0f, zh3Var.f[0].f);
                }
                zh3Var.n = false;
                xh3Var.c = false;
                xh3Var.b = false;
                aVar = ((e) zh3Var).actionBar;
                aVar.setEnabled(true);
                zh3Var.e.setEnabled(true);
                break;
            case 8:
                super.onAnimationEnd(animator);
                ((mi3) obj).P.p = false;
                break;
            case 9:
                sj3 sj3Var = (sj3) obj;
                sj3Var.M.a5(sj3Var.L, 0.0f);
                break;
            case 10:
                rl3 rl3Var = (rl3) obj;
                boolean z2 = rl3Var.H0;
                rl3Var.I0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    rl3Var.F0.setVisibility(8);
                }
                View view2 = rl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 11:
                rl3 rl3Var2 = ((kl3) obj).y0;
                rl3Var2.i3 = null;
                if (!rl3Var2.m3) {
                    ql3[] ql3VarArr = rl3Var2.f0;
                    ql3 ql3Var = ql3VarArr[0];
                    ql3 ql3Var2 = ql3VarArr[1];
                    ql3VarArr[0] = ql3Var2;
                    ql3VarArr[1] = ql3Var;
                    rl3Var2.A0.j(1.0f, ql3Var2.h);
                    rl3Var2.p5(false);
                    rl3Var2.F5(-1, true);
                    rl3Var2.f0[0].d.getClass();
                    rl3Var2.f0[1].d.getClass();
                }
                rl3Var2.f0[1].setVisibility(8);
                rl3Var2.j5(true);
                rl3Var2.j3 = false;
                rl3Var2.p3 = false;
                aVar2 = ((e) rl3Var2).actionBar;
                aVar2.setEnabled(true);
                rl3Var2.A0.setEnabled(true);
                rl3Var2.M2(rl3Var2.f0[0]);
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((nl3) obj).setScrollEnabled(true);
                break;
            case 13:
                wn3 wn3Var = (wn3) ((vn3) obj).b;
                int i = wn3.L;
                wn3Var.c();
                break;
            case 14:
                wn3 wn3Var2 = (wn3) obj;
                wn3Var2.d = null;
                wn3Var2.e();
                break;
            case 15:
                cp3 cp3Var = (cp3) obj;
                if (cp3Var.G0 <= 0.0f && (tu1Var = cp3Var.F0) != null && cp3Var.H0 == animator) {
                    tu1Var.t0(cp3Var.I0);
                    cp3Var.F0 = null;
                    break;
                }
                break;
            case 16:
                nw3 nw3Var = (nw3) obj;
                nw3Var.O = false;
                nw3Var.d.setTranslationY(0.0f);
                nw3Var.d.setAlpha(0.0f);
                nw3Var.c();
                nw3Var.V = 0.0f;
                nw3Var.k();
                break;
            case 17:
                ((ix3) obj).a.E1 = false;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((h04) obj).d = null;
                break;
            case 19:
                ((r44) obj).a0 = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ((a44) obj).n = null;
                break;
            case 21:
                j54 j54Var = (j54) obj;
                if (j54Var.w == animator) {
                    j54Var.w = null;
                    break;
                }
                break;
            case 22:
                tg4 tg4Var = (tg4) obj;
                FrameLayout frameLayout = tg4Var.b;
                y81 y81Var = (y81) tg4Var.c;
                if (y81Var.getParent() != null) {
                    frameLayout.removeView(y81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) tg4Var.d);
                break;
            case 23:
                ((yi4) obj).a();
                break;
            case 24:
                eq4 eq4Var = (eq4) obj;
                eq4Var.w = 1.0f;
                eq4Var.invalidate();
                break;
            case 25:
                super.onAnimationEnd(animator);
                aw4 aw4Var = ((vv4) obj).b;
                aw4Var.b.d = 0.0f;
                aw4Var.e0 = null;
                aw4Var.j(aw4Var.M);
                break;
            case 26:
                sw4 sw4Var = (sw4) ((zm0) obj).c;
                sw4Var.G.setVisibility(8);
                sw4Var.d.setVisibility(8);
                break;
            case 27:
                ((nz4) obj).b.r1.setVisibility(8);
                break;
            case 28:
                ed5 ed5Var = ((hc5) obj).o;
                ed5 ed5Var2 = ed5.o5;
                ed5Var.M0();
                ed5Var.b.invalidate();
                ed5Var.F1.invalidate();
                if (ed5Var.h2) {
                    ed5Var.h2 = false;
                    ed5Var.y0(true);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                uc5 uc5Var = (uc5) obj;
                uc5Var.G = null;
                ed5 ed5Var3 = uc5Var.L;
                ed5Var3.F1.invalidate();
                ed5Var3.P3.invalidate();
                ed5Var3.b.invalidate();
                ed5Var3.A1();
                uc5Var.H.clear();
                uc5Var.I.clear();
                break;
        }
    }
}
