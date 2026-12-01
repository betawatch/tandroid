// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class reb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ reb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                seb sebVar = (seb) this.b;
                sebVar.setTranslationY(0.0f);
                sebVar.d = null;
                break;
            case 1:
                ((kjb) this.b).e = false;
                break;
            case 2:
                ((urb) this.b).setVisibility(4);
                break;
            case 3:
                uvb uvbVar = ((jvb) this.b).a;
                if (!uvbVar.r1.b()) {
                    uvbVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 4:
                super.onAnimationEnd(animator);
                cn3 cn3Var = (cn3) ((fb) this.b).b;
                ((wvb) cn3Var.b).getTransitionParams().e();
                ((wvb) cn3Var.b).getTransitionParams().h = false;
                ((wvb) cn3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 5:
                ((r2c) this.b).setVisibility(8);
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((b3c) this.b).d = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((w4c) this.b).setScrollEnabled(true);
                break;
            case 8:
                un4 un4Var = ((l6c) this.b).f;
                un4Var.setScaleX(1.0f);
                un4Var.setScaleY(1.0f);
                un4Var.invalidate();
                break;
            case 9:
                p6c p6cVar = (p6c) this.b;
                p6cVar.M = 1.0f;
                p6cVar.h.invalidate();
                break;
            case 10:
                ((q7c) this.b).P = null;
                break;
            case 11:
                ((ibc) this.b).M = null;
                break;
            case 12:
                ucc uccVar = ((tcc) this.b).d;
                if (animator.equals(uccVar.L)) {
                    uccVar.L = null;
                    break;
                }
                break;
            case 13:
                UndoView undoView = (UndoView) this.b;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 14:
                pfc pfcVar = (pfc) this.b;
                if (pfcVar.a.getTag() == null) {
                    pfcVar.a.setVisibility(4);
                    break;
                }
                break;
            case 15:
                super.onAnimationEnd(animator);
                bhc bhcVar = (bhc) this.b;
                bhcVar.b = 0.0f;
                bhcVar.setTranslationY(0.0f);
                bhcVar.a = null;
                break;
            case 16:
                ihc ihcVar = (ihc) this.b;
                ihcVar.d = null;
                ihcVar.a = null;
                ihcVar.b = false;
                ihcVar.f.c.setAllowDrawCursor(true);
                break;
            case 17:
                flc flcVar = (flc) ((lm2) this.b).b;
                flcVar.G = true;
                flcVar.invalidate();
                break;
            case 18:
                aoc aocVar = (aoc) this.b;
                aocVar.K = false;
                aocVar.setEnabled(true);
                znc zncVar = aocVar.E;
                if (zncVar != null) {
                    zncVar.a(1.0f);
                }
                aocVar.invalidate();
                break;
            case 19:
                roc rocVar = (roc) this.b;
                rocVar.i = false;
                rocVar.l.setAlpha(35);
                rocVar.k.setAlpha(or7.m1);
                rocVar.j.setAlpha(35);
                rocVar.c();
                break;
            case 20:
                cpc cpcVar = ((apc) this.b).c;
                cpcVar.P = false;
                cpcVar.requestLayout();
                break;
            case 21:
                prc prcVar = (prc) this.b;
                prcVar.O = 0.0f;
                prcVar.P = 0.0f;
                orc orcVar = prcVar.d;
                orcVar.setScaleX(prcVar.U);
                orcVar.setScaleY(prcVar.U);
                TextureView textureView = prcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(prcVar.V);
                    textureView.setScaleY(prcVar.V);
                }
                prcVar.setTranslationY(0.0f);
                prcVar.setTranslationX(0.0f);
                prcVar.a0 = prcVar.W;
                prcVar.c0 = null;
                break;
            case 22:
                src srcVar = (src) this.b;
                srcVar.R = srcVar.Q ? 1.0f : 0.0f;
                srcVar.a(srcVar.S, srcVar.T);
                break;
            case 23:
                ((yrc) this.b).c.e();
                gl.L3(((yrc) this.b).a);
                if (((yrc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((yrc) this.b).a.getSystemService("window");
                    ((yrc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((yrc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 24:
                esc escVar = (esc) this.b;
                AnimatorSet animatorSet = escVar.R;
                escVar.K = false;
                escVar.U.e = false;
                if (escVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                escVar.c();
                break;
            case 25:
                ((msc) this.b).e.setVisibility(8);
                break;
            case 26:
                ((iuc) this.b).f();
                break;
            case 27:
                dwc dwcVar = (dwc) this.b;
                if (dwcVar.S0 == animator) {
                    dwcVar.S0 = null;
                    break;
                }
                break;
            case 28:
                bwc bwcVar = (bwc) this.b;
                bwcVar.n = false;
                bwcVar.r = null;
                bwcVar.c.setLayerType(0, null);
                break;
            default:
                jwc jwcVar = (jwc) this.b;
                jwcVar.O = 0.0f;
                jwcVar.P = 0.0f;
                jwcVar.c0 = null;
                break;
        }
    }
}
