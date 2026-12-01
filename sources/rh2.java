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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class rh2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        gu1 gu1Var;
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
                mm2 mm2Var = (mm2) obj;
                mm2Var.l = 1.0f;
                nm2 nm2Var = mm2Var.p;
                if (nm2Var.n.contains(mm2Var)) {
                    mm2Var.c.K();
                    lm2 lm2Var = mm2Var.d;
                    if (lm2Var != null) {
                        lm2Var.pause();
                        mm2Var.d.release(null);
                        mm2Var.d = null;
                    }
                    TextureView textureView = mm2Var.e;
                    if (textureView != null) {
                        gl.C2(textureView);
                        mm2Var.e = null;
                    }
                    mm2Var.f = false;
                    nm2Var.n.remove(mm2Var);
                }
                nm2Var.invalidate();
                break;
            case 2:
                fo2 fo2Var = (fo2) obj;
                fo2Var.h = 1.0f;
                fo2Var.invalidate();
                break;
            case 3:
                hz2 hz2Var = (hz2) obj;
                hz2Var.l = 1.0f;
                hz2Var.o = null;
                hz2Var.p = null;
                hz2Var.q = null;
                View view = hz2Var.G;
                if (view != null) {
                    if (hz2Var.h == 0 && hz2Var.F) {
                        view.setVisibility(8);
                    }
                    hz2Var.G.invalidate();
                }
                hz2Var.c = -1;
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
                AnimatorSet[] animatorSetArr2 = ((t73) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 7:
                eh3 eh3Var = (eh3) obj;
                gh3 gh3Var = eh3Var.n;
                gh3Var.h = null;
                boolean z = gh3Var.s;
                fh3[] fh3VarArr = gh3Var.f;
                if (z) {
                    fh3VarArr[1].setVisibility(8);
                } else {
                    fh3 fh3Var = fh3VarArr[0];
                    fh3VarArr[0] = fh3VarArr[1];
                    fh3VarArr[1] = fh3Var;
                    fh3Var.setVisibility(8);
                    gh3Var.x = gh3Var.f[0].f == gh3Var.e.getFirstTabId();
                    gh3Var.e.i(1.0f, gh3Var.f[0].f);
                }
                gh3Var.n = false;
                eh3Var.c = false;
                eh3Var.b = false;
                aVar = ((e) gh3Var).actionBar;
                aVar.setEnabled(true);
                gh3Var.e.setEnabled(true);
                break;
            case 8:
                super.onAnimationEnd(animator);
                ((th3) obj).P.p = false;
                break;
            case 9:
                zi3 zi3Var = (zi3) obj;
                zi3Var.M.a5(zi3Var.L, 0.0f);
                break;
            case 10:
                yk3 yk3Var = (yk3) obj;
                boolean z2 = yk3Var.H0;
                yk3Var.I0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    yk3Var.F0.setVisibility(8);
                }
                View view2 = yk3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 11:
                yk3 yk3Var2 = ((rk3) obj).u0;
                yk3Var2.i3 = null;
                if (!yk3Var2.m3) {
                    xk3[] xk3VarArr = yk3Var2.f0;
                    xk3 xk3Var = xk3VarArr[0];
                    xk3 xk3Var2 = xk3VarArr[1];
                    xk3VarArr[0] = xk3Var2;
                    xk3VarArr[1] = xk3Var;
                    yk3Var2.A0.j(1.0f, xk3Var2.h);
                    yk3Var2.p5(false);
                    yk3Var2.F5(-1, true);
                    yk3Var2.f0[0].d.getClass();
                    yk3Var2.f0[1].d.getClass();
                }
                yk3Var2.f0[1].setVisibility(8);
                yk3Var2.j5(true);
                yk3Var2.j3 = false;
                yk3Var2.p3 = false;
                aVar2 = ((e) yk3Var2).actionBar;
                aVar2.setEnabled(true);
                yk3Var2.A0.setEnabled(true);
                yk3Var2.M2(yk3Var2.f0[0]);
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((uk3) obj).setScrollEnabled(true);
                break;
            case 13:
                dn3 dn3Var = (dn3) ((cn3) obj).b;
                int i = dn3.L;
                dn3Var.c();
                break;
            case 14:
                dn3 dn3Var2 = (dn3) obj;
                dn3Var2.d = null;
                dn3Var2.e();
                break;
            case 15:
                ho3 ho3Var = (ho3) obj;
                if (ho3Var.G0 <= 0.0f && (gu1Var = ho3Var.F0) != null && ho3Var.H0 == animator) {
                    gu1Var.t0(ho3Var.I0);
                    ho3Var.F0 = null;
                    break;
                }
                break;
            case 16:
                tv3 tv3Var = (tv3) obj;
                tv3Var.O = false;
                tv3Var.d.setTranslationY(0.0f);
                tv3Var.d.setAlpha(0.0f);
                tv3Var.c();
                tv3Var.V = 0.0f;
                tv3Var.k();
                break;
            case 17:
                ((ow3) obj).a.E1 = false;
                break;
            case 18:
                super.onAnimationEnd(animator);
                ((mz3) obj).d = null;
                break;
            case 19:
                ((w34) obj).a0 = null;
                break;
            case 20:
                super.onAnimationEnd(animator);
                ((f34) obj).n = null;
                break;
            case 21:
                o44 o44Var = (o44) obj;
                if (o44Var.w == animator) {
                    o44Var.w = null;
                    break;
                }
                break;
            case 22:
                xf4 xf4Var = (xf4) obj;
                FrameLayout frameLayout = xf4Var.b;
                m81 m81Var = (m81) xf4Var.c;
                if (m81Var.getParent() != null) {
                    frameLayout.removeView(m81Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((fb) xf4Var.d);
                break;
            case 23:
                ((di4) obj).a();
                break;
            case 24:
                kp4 kp4Var = (kp4) obj;
                kp4Var.w = 1.0f;
                kp4Var.invalidate();
                break;
            case 25:
                super.onAnimationEnd(animator);
                gv4 gv4Var = ((bv4) obj).b;
                gv4Var.b.d = 0.0f;
                gv4Var.e0 = null;
                gv4Var.j(gv4Var.M);
                break;
            case 26:
                yv4 yv4Var = (yv4) ((nm0) obj).c;
                yv4Var.G.setVisibility(8);
                yv4Var.d.setVisibility(8);
                break;
            case 27:
                ((sy4) obj).b.r1.setVisibility(8);
                break;
            case 28:
                jc5 jc5Var = ((mb5) obj).o;
                jc5 jc5Var2 = jc5.o5;
                jc5Var.M0();
                jc5Var.b.invalidate();
                jc5Var.F1.invalidate();
                if (jc5Var.h2) {
                    jc5Var.h2 = false;
                    jc5Var.y0(true);
                    break;
                }
                break;
            default:
                super.onAnimationEnd(animator);
                zb5 zb5Var = (zb5) obj;
                zb5Var.G = null;
                jc5 jc5Var3 = zb5Var.L;
                jc5Var3.F1.invalidate();
                jc5Var3.P3.invalidate();
                jc5Var3.b.invalidate();
                jc5Var3.A1();
                zb5Var.H.clear();
                zb5Var.I.clear();
                break;
        }
    }
}
