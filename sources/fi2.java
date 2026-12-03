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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fi2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        uu1 uu1Var;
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
                bn2 bn2Var = (bn2) obj;
                bn2Var.l = 1.0f;
                cn2 cn2Var = bn2Var.p;
                if (cn2Var.n.contains(bn2Var)) {
                    bn2Var.c.K();
                    an2 an2Var = bn2Var.d;
                    if (an2Var != null) {
                        an2Var.pause();
                        bn2Var.d.release(null);
                        bn2Var.d = null;
                    }
                    TextureView textureView = bn2Var.e;
                    if (textureView != null) {
                        pl.D2(textureView);
                        bn2Var.e = null;
                    }
                    bn2Var.f = false;
                    cn2Var.n.remove(bn2Var);
                }
                cn2Var.invalidate();
                break;
            case 2:
                to2 to2Var = (to2) obj;
                to2Var.h = 1.0f;
                to2Var.invalidate();
                break;
            case 3:
                b03 b03Var = (b03) obj;
                b03Var.l = 1.0f;
                b03Var.o = null;
                b03Var.p = null;
                b03Var.q = null;
                View view = b03Var.G;
                if (view != null) {
                    if (b03Var.h == 0 && b03Var.F) {
                        view.setVisibility(8);
                    }
                    b03Var.G.invalidate();
                }
                b03Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((n83) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 7:
                yh3 yh3Var = (yh3) obj;
                ai3 ai3Var = yh3Var.n;
                ai3Var.h = null;
                boolean z = ai3Var.s;
                zh3[] zh3VarArr = ai3Var.f;
                if (z) {
                    zh3VarArr[1].setVisibility(8);
                } else {
                    zh3 zh3Var = zh3VarArr[0];
                    zh3VarArr[0] = zh3VarArr[1];
                    zh3VarArr[1] = zh3Var;
                    zh3Var.setVisibility(8);
                    ai3Var.x = ai3Var.f[0].f == ai3Var.e.getFirstTabId();
                    ai3Var.e.i(1.0f, ai3Var.f[0].f);
                }
                ai3Var.n = false;
                yh3Var.c = false;
                yh3Var.b = false;
                aVar = ((e) ai3Var).actionBar;
                aVar.setEnabled(true);
                ai3Var.e.setEnabled(true);
                break;
            case 8:
                super.onAnimationEnd(animator);
                ((ni3) obj).P.p = false;
                break;
            case 9:
                tj3 tj3Var = (tj3) obj;
                tj3Var.M.a5(tj3Var.L, 0.0f);
                break;
            case 10:
                sl3 sl3Var = (sl3) obj;
                boolean z2 = sl3Var.H0;
                sl3Var.I0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    sl3Var.F0.setVisibility(8);
                }
                View view2 = sl3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 11:
                sl3 sl3Var2 = ((ll3) obj).y0;
                sl3Var2.i3 = null;
                if (!sl3Var2.m3) {
                    rl3[] rl3VarArr = sl3Var2.f0;
                    rl3 rl3Var = rl3VarArr[0];
                    rl3 rl3Var2 = rl3VarArr[1];
                    rl3VarArr[0] = rl3Var2;
                    rl3VarArr[1] = rl3Var;
                    sl3Var2.A0.j(1.0f, rl3Var2.h);
                    sl3Var2.p5(false);
                    sl3Var2.F5(-1, true);
                    sl3Var2.f0[0].d.getClass();
                    sl3Var2.f0[1].d.getClass();
                }
                sl3Var2.f0[1].setVisibility(8);
                sl3Var2.j5(true);
                sl3Var2.j3 = false;
                sl3Var2.p3 = false;
                aVar2 = ((e) sl3Var2).actionBar;
                aVar2.setEnabled(true);
                sl3Var2.A0.setEnabled(true);
                sl3Var2.M2(sl3Var2.f0[0]);
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((ol3) obj).setScrollEnabled(true);
                break;
            case 13:
                xn3 xn3Var = (xn3) ((wn3) obj).b;
                int i = xn3.L;
                xn3Var.c();
                break;
            case 14:
                xn3 xn3Var2 = (xn3) obj;
                xn3Var2.d = null;
                xn3Var2.e();
                break;
            case 15:
                dp3 dp3Var = (dp3) obj;
                if (dp3Var.G0 <= 0.0f && (uu1Var = dp3Var.F0) != null && dp3Var.H0 == animator) {
                    uu1Var.t0(dp3Var.I0);
                    dp3Var.F0 = null;
                    break;
                }
                break;
            case 16:
                ow3 ow3Var = (ow3) obj;
                ow3Var.O = false;
                ow3Var.d.setTranslationY(0.0f);
                ow3Var.d.setAlpha(0.0f);
                ow3Var.c();
                ow3Var.V = 0.0f;
                ow3Var.k();
                break;
            case 17:
                ((jx3) obj).a.E1 = false;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((i04) obj).d = null;
                break;
            case 19:
                ((s44) obj).a0 = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ((b44) obj).n = null;
                break;
            case 21:
                k54 k54Var = (k54) obj;
                if (k54Var.w == animator) {
                    k54Var.w = null;
                    break;
                }
                break;
            case 22:
                tg4 tg4Var = (tg4) obj;
                FrameLayout frameLayout = tg4Var.b;
                z81 z81Var = (z81) tg4Var.c;
                if (z81Var.getParent() != null) {
                    frameLayout.removeView(z81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((gb) tg4Var.d);
                break;
            case 23:
                ((yi4) obj).a();
                break;
            case 24:
                fq4 fq4Var = (fq4) obj;
                fq4Var.w = 1.0f;
                fq4Var.invalidate();
                break;
            case 25:
                super.onAnimationEnd(animator);
                bw4 bw4Var = ((wv4) obj).b;
                bw4Var.b.d = 0.0f;
                bw4Var.e0 = null;
                bw4Var.j(bw4Var.M);
                break;
            case 26:
                tw4 tw4Var = (tw4) ((an0) obj).c;
                tw4Var.G.setVisibility(8);
                tw4Var.d.setVisibility(8);
                break;
            case 27:
                ((oz4) obj).b.r1.setVisibility(8);
                break;
            case 28:
                fd5 fd5Var = ((ic5) obj).o;
                fd5 fd5Var2 = fd5.o5;
                fd5Var.M0();
                fd5Var.b.invalidate();
                fd5Var.F1.invalidate();
                if (fd5Var.h2) {
                    fd5Var.h2 = false;
                    fd5Var.y0(true);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                vc5 vc5Var = (vc5) obj;
                vc5Var.G = null;
                fd5 fd5Var3 = vc5Var.L;
                fd5Var3.F1.invalidate();
                fd5Var3.P3.invalidate();
                fd5Var3.b.invalidate();
                fd5Var3.A1();
                vc5Var.H.clear();
                vc5Var.I.clear();
                break;
        }
    }
}
