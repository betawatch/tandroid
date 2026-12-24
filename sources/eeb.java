// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class eeb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eeb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                neb nebVar = (neb) obj;
                nebVar.setCategoriesShownT(((Float) nebVar.x3.getAnimatedValue()).floatValue());
                nebVar.x3 = null;
                break;
            case 1:
                ngb ngbVar = (ngb) obj;
                ngbVar.s1.setVisibility(8);
                ngbVar.v1.setImageDrawable(null);
                break;
            case 2:
                int i = 0;
                while (true) {
                    x95[] x95VarArr = (x95[]) obj;
                    if (i >= x95VarArr.length) {
                        break;
                    } else {
                        x95 x95Var = x95VarArr[i];
                        if (x95Var != null) {
                            x95Var.c = false;
                        }
                        i++;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((xgb) obj).I = null;
                break;
            case 4:
            default:
                super.onAnimationEnd(animator);
                break;
            case 5:
                ajb ajbVar = (ajb) obj;
                ajbVar.J = false;
                ajbVar.I = 0.0f;
                ajbVar.invalidate();
                ajbVar.requestLayout();
                ajbVar.L.requestLayout();
                break;
            case 6:
                ((vlb) obj).O = false;
                break;
            case 7:
                tlb tlbVar = (tlb) obj;
                tlbVar.setTranslationY(0.0f);
                tlbVar.d = null;
                break;
            case 8:
                ((uqb) obj).e = false;
                break;
            case 9:
                ((ezb) obj).setVisibility(4);
                break;
            case 10:
                g1c g1cVar = (g1c) obj;
                if (g1cVar.G == animator) {
                    g1cVar.G = null;
                    g1cVar.x = null;
                    g1cVar.E = -1;
                    g1cVar.F = 1.0f;
                    g1cVar.getTextView().setAlpha(1.0f);
                    g1cVar.requestLayout();
                    g1cVar.invalidate();
                    break;
                }
                break;
            case 11:
                k3c k3cVar = ((z2c) obj).a;
                if (!k3cVar.r1.a()) {
                    k3cVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 12:
                super.onAnimationEnd(animator);
                ro3 ro3Var = (ro3) ((jb) obj).b;
                ((m3c) ro3Var.b).getTransitionParams().e();
                ((m3c) ro3Var.b).getTransitionParams().h = false;
                ((m3c) ro3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 13:
                ((mac) obj).setVisibility(8);
                break;
            case 14:
                super.onAnimationEnd(animator);
                ((wac) obj).d = null;
                break;
            case 15:
                super.onAnimationEnd(animator);
                ((qcc) obj).setScrollEnabled(true);
                break;
            case 16:
                es1 es1Var = ((fec) obj).f;
                es1Var.setScaleX(1.0f);
                es1Var.setScaleY(1.0f);
                es1Var.invalidate();
                break;
            case 17:
                jec jecVar = (jec) obj;
                jecVar.M = 1.0f;
                jecVar.h.invalidate();
                break;
            case 18:
                ((jfc) obj).P = null;
                break;
            case 19:
                ((djc) obj).M = null;
                break;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 21:
                mnc mncVar = (mnc) obj;
                if (mncVar.a.getTag() == null) {
                    mncVar.a.setVisibility(4);
                    break;
                }
                break;
            case 22:
                super.onAnimationEnd(animator);
                gpc gpcVar = (gpc) obj;
                gpcVar.b = 0.0f;
                gpcVar.setTranslationY(0.0f);
                gpcVar.a = null;
                break;
            case 23:
                opc opcVar = (opc) obj;
                opcVar.d = null;
                opcVar.a = null;
                opcVar.b = false;
                opcVar.f.c.setAllowDrawCursor(true);
                break;
            case 24:
                ttc ttcVar = (ttc) ((sn2) obj).b;
                ttcVar.K = true;
                ttcVar.invalidate();
                break;
            case 25:
                nwc nwcVar = (nwc) obj;
                nwcVar.K = false;
                nwcVar.setEnabled(true);
                mwc mwcVar = nwcVar.E;
                if (mwcVar != null) {
                    mwcVar.a(1.0f);
                }
                nwcVar.invalidate();
                break;
            case 26:
                dxc dxcVar = (dxc) obj;
                dxcVar.i = false;
                dxcVar.l.setAlpha(35);
                dxcVar.k.setAlpha(xw7.m1);
                dxcVar.j.setAlpha(35);
                dxcVar.c();
                break;
            case 27:
                oxc oxcVar = ((mxc) obj).c;
                oxcVar.P = false;
                oxcVar.requestLayout();
                break;
            case 28:
                c0d c0dVar = (c0d) obj;
                c0dVar.O = 0.0f;
                c0dVar.P = 0.0f;
                b0d b0dVar = c0dVar.d;
                b0dVar.setScaleX(c0dVar.U);
                b0dVar.setScaleY(c0dVar.U);
                TextureView textureView = c0dVar.e;
                if (textureView != null) {
                    textureView.setScaleX(c0dVar.V);
                    textureView.setScaleY(c0dVar.V);
                }
                c0dVar.setTranslationY(0.0f);
                c0dVar.setTranslationX(0.0f);
                c0dVar.a0 = c0dVar.W;
                c0dVar.c0 = null;
                break;
            case 29:
                f0d f0dVar = (f0d) obj;
                f0dVar.R = f0dVar.Q ? 1.0f : 0.0f;
                f0dVar.a(f0dVar.S, f0dVar.T);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                lp9 lp9Var = (lp9) this.b;
                cd9 cd9Var = ((bib) ((ArrayList) lp9Var.d).get(lp9Var.c)).c;
                cd9Var.M = 2;
                cd9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
