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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class bk2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bk2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a aVar;
        a aVar2;
        rv1 rv1Var;
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                CheckBox checkBox = (CheckBox) obj;
                if (animator.equals(checkBox.s)) {
                    checkBox.s = null;
                }
                if (!checkBox.y) {
                    checkBox.K = null;
                    break;
                }
                break;
            case 1:
                CheckBoxBase checkBoxBase = (CheckBoxBase) obj;
                if (animator.equals(checkBoxBase.p)) {
                    checkBoxBase.p = null;
                }
                if (!checkBoxBase.q) {
                    checkBoxBase.C = null;
                    break;
                }
                break;
            case 2:
                yo2 yo2Var = (yo2) obj;
                yo2Var.l = 1.0f;
                zo2 zo2Var = yo2Var.p;
                if (zo2Var.n.contains(yo2Var)) {
                    yo2Var.c.J();
                    xo2 xo2Var = yo2Var.d;
                    if (xo2Var != null) {
                        xo2Var.pause();
                        yo2Var.d.release(null);
                        yo2Var.d = null;
                    }
                    TextureView textureView = yo2Var.e;
                    if (textureView != null) {
                        cm.E2(textureView);
                        yo2Var.e = null;
                    }
                    yo2Var.f = false;
                    zo2Var.n.remove(yo2Var);
                }
                zo2Var.invalidate();
                break;
            case 3:
                sq2 sq2Var = (sq2) obj;
                sq2Var.h = 1.0f;
                sq2Var.invalidate();
                break;
            case 4:
                z13 z13Var = (z13) obj;
                z13Var.k = 1.0f;
                z13Var.n = null;
                z13Var.o = null;
                z13Var.p = null;
                View view = z13Var.F;
                if (view != null) {
                    if (z13Var.g == 0 && z13Var.E) {
                        view.setVisibility(8);
                    }
                    z13Var.F.invalidate();
                }
                z13Var.c = -1;
                break;
            case 5:
                ((CropAreaView) obj).g0 = null;
                break;
            case 6:
                AnimatorSet[] animatorSetArr = (AnimatorSet[]) obj;
                if (animator.equals(animatorSetArr[0])) {
                    animatorSetArr[0] = null;
                    break;
                }
                break;
            case 7:
                AnimatorSet[] animatorSetArr2 = ((oa3) obj).n;
                if (animator.equals(animatorSetArr2[0])) {
                    animatorSetArr2[0] = null;
                    break;
                }
                break;
            case 8:
                jl3 jl3Var = (jl3) obj;
                ll3 ll3Var = jl3Var.n;
                ll3Var.h = null;
                boolean z = ll3Var.s;
                kl3[] kl3VarArr = ll3Var.f;
                if (z) {
                    kl3VarArr[1].setVisibility(8);
                } else {
                    kl3 kl3Var = kl3VarArr[0];
                    kl3VarArr[0] = kl3VarArr[1];
                    kl3VarArr[1] = kl3Var;
                    kl3Var.setVisibility(8);
                    ll3Var.x = ll3Var.f[0].f == ll3Var.e.getFirstTabId();
                    ll3Var.e.j(1.0f, ll3Var.f[0].f);
                }
                ll3Var.n = false;
                jl3Var.c = false;
                jl3Var.b = false;
                aVar = ((e) ll3Var).actionBar;
                aVar.setEnabled(true);
                ll3Var.e.setEnabled(true);
                break;
            case 9:
                super.onAnimationEnd(animator);
                ((yl3) obj).S.p = false;
                break;
            case 10:
                cn3 cn3Var = (cn3) obj;
                cn3Var.M.i5(cn3Var.L, 0.0f);
                break;
            case 11:
                bp3 bp3Var = (bp3) obj;
                boolean z2 = bp3Var.K0;
                bp3Var.L0 = z2 ? 1.0f : 0.0f;
                if (!z2) {
                    bp3Var.I0.setVisibility(8);
                }
                View view2 = bp3Var.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    break;
                }
                break;
            case 12:
                bp3 bp3Var2 = ((uo3) obj).i0;
                bp3Var2.l3 = null;
                if (!bp3Var2.p3) {
                    ap3[] ap3VarArr = bp3Var2.i0;
                    ap3 ap3Var = ap3VarArr[0];
                    ap3 ap3Var2 = ap3VarArr[1];
                    ap3VarArr[0] = ap3Var2;
                    ap3VarArr[1] = ap3Var;
                    bp3Var2.D0.j(1.0f, ap3Var2.h);
                    bp3Var2.y5(false);
                    bp3Var2.O5(-1, true);
                    bp3Var2.i0[0].d.getClass();
                    bp3Var2.i0[1].d.getClass();
                }
                bp3Var2.i0[1].setVisibility(8);
                bp3Var2.r5(true);
                bp3Var2.m3 = false;
                bp3Var2.s3 = false;
                aVar2 = ((e) bp3Var2).actionBar;
                aVar2.setEnabled(true);
                bp3Var2.D0.setEnabled(true);
                bp3Var2.T2(bp3Var2.i0[0]);
                break;
            case 13:
                super.onAnimationEnd(animator);
                ((xo3) obj).setScrollEnabled(true);
                break;
            case 14:
                gr3 gr3Var = (gr3) ((fr3) obj).b;
                int i2 = gr3.O;
                gr3Var.c();
                break;
            case 15:
                gr3 gr3Var2 = (gr3) obj;
                gr3Var2.d = null;
                gr3Var2.e();
                break;
            case 16:
                ns3 ns3Var = (ns3) obj;
                if (ns3Var.J0 <= 0.0f && (rv1Var = ns3Var.I0) != null && ns3Var.K0 == animator) {
                    rv1Var.v0(ns3Var.L0);
                    ns3Var.I0 = null;
                    break;
                }
                break;
            case 17:
                yz3 yz3Var = (yz3) obj;
                yz3Var.R = false;
                yz3Var.d.setTranslationY(0.0f);
                yz3Var.d.setAlpha(0.0f);
                yz3Var.c();
                yz3Var.b0 = 0.0f;
                yz3Var.k();
                break;
            case 18:
                ((c14) obj).a.H1 = false;
                break;
            case 19:
                super.onAnimationEnd(animator);
                ((a44) obj).b = null;
                break;
            case 20:
                ((i84) obj).d0 = null;
                break;
            case 21:
                super.onAnimationEnd(animator);
                ((r74) obj).h = null;
                break;
            case 22:
                a94 a94Var = (a94) obj;
                if (a94Var.w == animator) {
                    a94Var.w = null;
                    break;
                }
                break;
            case 23:
                tg4 tg4Var = (tg4) obj;
                if (tg4Var.p0 == animator) {
                    tg4Var.p0 = null;
                    tg4Var.o0 = 1.0f;
                    tg4Var.z0 = false;
                    tg4Var.C0 = false;
                    tg4Var.w();
                    tg4Var.requestLayout();
                    tg4Var.invalidate();
                    break;
                }
                break;
            case 24:
                ((s34) obj).run();
                break;
            case 25:
                ih4 ih4Var = (ih4) ((bh4) obj).d;
                ih4Var.K = -1;
                ih4Var.L = 1.0f;
                while (i < ih4Var.getChildCount()) {
                    ih4Var.getChildAt(i).setAlpha(1.0f);
                    ih4Var.getChildAt(i).setTranslationY(0.0f);
                    i++;
                }
                ih4Var.requestLayout();
                break;
            case 26:
                ih4 ih4Var2 = (ih4) obj;
                ih4Var2.K = -1;
                ih4Var2.L = 1.0f;
                ArrayList arrayList = ih4Var2.d;
                int size = arrayList.size();
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    ((dh4) obj2).setAlpha(1.0f);
                }
                ih4Var2.requestLayout();
                break;
            case 27:
                pl4 pl4Var = (pl4) obj;
                FrameLayout frameLayout = pl4Var.b;
                ea1 ea1Var = (ea1) pl4Var.c;
                if (ea1Var.getParent() != null) {
                    frameLayout.removeView(ea1Var);
                }
                frameLayout.getViewTreeObserver().removeOnPreDrawListener((jb) pl4Var.d);
                break;
            case 28:
                ((un4) obj).a();
                break;
            default:
                fv4 fv4Var = (fv4) obj;
                fv4Var.w = 1.0f;
                fv4Var.invalidate();
                break;
        }
    }
}
