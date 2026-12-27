// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBox;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.Crop.CropAreaView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class pi2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public pi2(v62 v62Var, bo9 bo9Var) {
        this.a = (byte) 1;
        this.b = v62Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        hw1 hw1Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                gtd gtdVar = (gtd) obj;
                gtdVar.c = null;
                gtdVar.a.setShader(null);
                gtdVar.n = null;
                gtdVar.r = null;
                gtdVar.setImageDrawable(null);
                an.F2(gtdVar);
                break;
            case 1:
                v62 v62Var = (v62) obj;
                ht4 ht4Var = v62Var.b;
                ht4Var.setAlpha(1.0f);
                bo9.w0(ht4Var);
                ((gk2) v62Var.d).c.removeView(ht4Var);
                break;
            case 2:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.K = null;
                    break;
                }
                break;
            case 3:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.E = null;
                    break;
                }
                break;
            case 4:
                rp2 rp2Var = (rp2) obj;
                rp2Var.l = 1.0f;
                sp2 sp2Var = rp2Var.p;
                if (sp2Var.n.contains(rp2Var)) {
                    rp2Var.c.J();
                    qp2 qp2Var = rp2Var.d;
                    if (qp2Var != null) {
                        qp2Var.pause();
                        rp2Var.d.release(null);
                        rp2Var.d = null;
                    }
                    TextureView textureView = rp2Var.e;
                    if (textureView != null) {
                        an.F2(textureView);
                        rp2Var.e = null;
                    }
                    rp2Var.f = false;
                    sp2Var.n.remove(rp2Var);
                }
                sp2Var.invalidate();
                break;
            case 5:
                mr2 mr2Var = (mr2) obj;
                mr2Var.h = 1.0f;
                mr2Var.invalidate();
                break;
            case 6:
                s23 s23Var = (s23) obj;
                s23Var.k = 1.0f;
                s23Var.n = null;
                s23Var.o = null;
                s23Var.p = null;
                View view = s23Var.F;
                if (view != null) {
                    if (s23Var.g == 0 && s23Var.E) {
                        view.setVisibility(8);
                    }
                    s23Var.F.invalidate();
                }
                s23Var.c = -1;
                break;
            case 7:
                ((CropAreaView) obj).g0 = null;
                break;
            case 8:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 9:
                AnimatorSet[] animatorSetArr2 = ((jb3) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 10:
                fm3 fm3Var = (fm3) obj;
                hm3 hm3Var = fm3Var.n;
                hm3Var.h = null;
                boolean z = hm3Var.s;
                gm3[] gm3VarArr = hm3Var.f;
                if (z) {
                    gm3VarArr[1].setVisibility(8);
                } else {
                    gm3 gm3Var = gm3VarArr[0];
                    gm3VarArr[0] = gm3VarArr[1];
                    gm3VarArr[1] = gm3Var;
                    gm3Var.setVisibility(8);
                    hm3Var.x = hm3Var.f[0].f == hm3Var.e.getFirstTabId();
                    hm3Var.e.j(1.0f, hm3Var.f[0].f);
                }
                hm3Var.n = false;
                fm3Var.c = false;
                fm3Var.b = false;
                aVar = ((e) hm3Var).actionBar;
                aVar.setEnabled(true);
                hm3Var.e.setEnabled(true);
                break;
            case 11:
                super.onAnimationEnd(animator);
                ((vm3) obj).S.p = false;
                break;
            case 12:
                zn3 zn3Var = (zn3) obj;
                zn3Var.M.i5(zn3Var.L, 0.0f);
                break;
            case 13:
                yp3 yp3Var = (yp3) obj;
                boolean z2 = yp3Var.K0;
                yp3Var.L0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    yp3Var.I0.setVisibility(8);
                }
                View view2 = yp3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 14:
                yp3 yp3Var2 = ((rp3) obj).i0;
                yp3Var2.l3 = null;
                if (!yp3Var2.p3) {
                    xp3[] xp3VarArr = yp3Var2.i0;
                    xp3 xp3Var = xp3VarArr[0];
                    xp3 xp3Var2 = xp3VarArr[1];
                    xp3VarArr[0] = xp3Var2;
                    xp3VarArr[1] = xp3Var;
                    yp3Var2.D0.j(1.0f, xp3Var2.h);
                    yp3Var2.x5(false);
                    yp3Var2.N5(-1, true);
                    yp3Var2.i0[0].d.getClass();
                    yp3Var2.i0[1].d.getClass();
                }
                yp3Var2.i0[1].setVisibility(8);
                yp3Var2.r5(true);
                yp3Var2.m3 = false;
                yp3Var2.s3 = false;
                aVar2 = ((e) yp3Var2).actionBar;
                aVar2.setEnabled(true);
                yp3Var2.D0.setEnabled(true);
                yp3Var2.T2(yp3Var2.i0[0]);
                break;
            case 15:
                super.onAnimationEnd(animator);
                ((up3) obj).setScrollEnabled(true);
                break;
            case 16:
                ds3 ds3Var = (ds3) ((cs3) obj).b;
                int i2 = ds3.O;
                ds3Var.c();
                break;
            case 17:
                ds3 ds3Var2 = (ds3) obj;
                ds3Var2.d = null;
                ds3Var2.e();
                break;
            case 18:
                mt3 mt3Var = (mt3) obj;
                if (mt3Var.J0 <= 0.0f && (hw1Var = mt3Var.I0) != null && mt3Var.K0 == animator) {
                    hw1Var.v0(mt3Var.L0);
                    mt3Var.I0 = null;
                    break;
                }
                break;
            case 19:
                a14 a14Var = (a14) obj;
                a14Var.R = false;
                a14Var.d.setTranslationY(0.0f);
                a14Var.d.setAlpha(0.0f);
                a14Var.c();
                a14Var.b0 = 0.0f;
                a14Var.k();
                break;
            case 20:
                ((d24) obj).a.H1 = false;
                break;
            case 21:
                super.onAnimationEnd(animator);
                ((a54) obj).b = null;
                break;
            case 22:
                ((i94) obj).d0 = null;
                break;
            case 23:
                super.onAnimationEnd(animator);
                ((r84) obj).h = null;
                break;
            case 24:
                aa4 aa4Var = (aa4) obj;
                if (aa4Var.w == animator) {
                    aa4Var.w = null;
                    break;
                }
                break;
            case 25:
                ph4 ph4Var = (ph4) obj;
                if (ph4Var.q0 == animator) {
                    ph4Var.q0 = null;
                    ph4Var.p0 = 1.0f;
                    ph4Var.A0 = false;
                    ph4Var.D0 = false;
                    ph4Var.w();
                    ph4Var.requestLayout();
                    ph4Var.invalidate();
                    break;
                }
                break;
            case 26:
                ((d34) obj).run();
                break;
            case 27:
                ei4 ei4Var = (ei4) ((xh4) obj).d;
                ei4Var.K = -1;
                ei4Var.L = 1.0f;
                while (i < ei4Var.getChildCount()) {
                    ei4Var.getChildAt(i).setAlpha(1.0f);
                    ei4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                ei4Var.requestLayout();
                break;
            case 28:
                ei4 ei4Var2 = (ei4) obj;
                ei4Var2.K = -1;
                ei4Var2.L = 1.0f;
                ArrayList arrayList = ei4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((zh4) obj2).setAlpha(1.0f);
                }
                ei4Var2.requestLayout();
                break;
            default:
                lm4 lm4Var = (lm4) obj;
                FrameLayout frameLayout = lm4Var.b;
                xa1 xa1Var = (xa1) lm4Var.c;
                if (xa1Var.getParent() != null) {
                    frameLayout.removeView(xa1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) lm4Var.d);
                break;
        }
    }

    public /* synthetic */ pi2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
