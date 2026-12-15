// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class kcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tcb tcbVar = (tcb) obj;
                tcbVar.setCategoriesShownT(((Float) tcbVar.y3.getAnimatedValue()).floatValue());
                tcbVar.y3 = null;
                break;
            case 1:
                seb sebVar = (seb) obj;
                sebVar.s1.setVisibility(8);
                sebVar.v1.setImageDrawable(null);
                break;
            case 2:
                int i = 0;
                while (true) {
                    r95[] r95VarArr = (r95[]) obj;
                    if (i >= r95VarArr.length) {
                        break;
                    } else {
                        r95 r95Var = r95VarArr[i];
                        if (r95Var != null) {
                            r95Var.c = false;
                        }
                        i++;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((dfb) obj).I = null;
                break;
            case 4:
            default:
                super.onAnimationEnd(animator);
                break;
            case 5:
                ghb ghbVar = (ghb) obj;
                ghbVar.J = false;
                ghbVar.I = 0.0f;
                ghbVar.invalidate();
                ghbVar.requestLayout();
                ghbVar.L.requestLayout();
                break;
            case 6:
                ((xjb) obj).O = false;
                break;
            case 7:
                vjb vjbVar = (vjb) obj;
                vjbVar.setTranslationY(0.0f);
                vjbVar.d = null;
                break;
            case 8:
                ((nob) obj).e = false;
                break;
            case 9:
                ((xwb) obj).setVisibility(4);
                break;
            case 10:
                xyb xybVar = (xyb) obj;
                if (xybVar.G == animator) {
                    xybVar.G = null;
                    xybVar.x = null;
                    xybVar.E = -1;
                    xybVar.F = 1.0f;
                    xybVar.getTextView().setAlpha(1.0f);
                    xybVar.requestLayout();
                    xybVar.invalidate();
                    break;
                }
                break;
            case 11:
                a1c a1cVar = ((p0c) obj).a;
                if (!a1cVar.r1.a()) {
                    a1cVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 12:
                super.onAnimationEnd(animator);
                qo3 qo3Var = (qo3) ((jb) obj).b;
                ((c1c) qo3Var.b).getTransitionParams().e();
                ((c1c) qo3Var.b).getTransitionParams().h = false;
                ((c1c) qo3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 13:
                ((x7c) obj).setVisibility(8);
                break;
            case 14:
                super.onAnimationEnd(animator);
                ((h8c) obj).d = null;
                break;
            case 15:
                super.onAnimationEnd(animator);
                ((bac) obj).setScrollEnabled(true);
                break;
            case 16:
                ls1 ls1Var = ((qbc) obj).f;
                ls1Var.setScaleX(1.0f);
                ls1Var.setScaleY(1.0f);
                ls1Var.invalidate();
                break;
            case 17:
                ubc ubcVar = (ubc) obj;
                ubcVar.M = 1.0f;
                ubcVar.h.invalidate();
                break;
            case 18:
                ((vcc) obj).P = null;
                break;
            case 19:
                ((ogc) obj).M = null;
                break;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 21:
                ukc ukcVar = (ukc) obj;
                if (ukcVar.a.getTag() == null) {
                    ukcVar.a.setVisibility(4);
                    break;
                }
                break;
            case 22:
                super.onAnimationEnd(animator);
                gmc gmcVar = (gmc) obj;
                gmcVar.b = 0.0f;
                gmcVar.setTranslationY(0.0f);
                gmcVar.a = null;
                break;
            case 23:
                omc omcVar = (omc) obj;
                omcVar.d = null;
                omcVar.a = null;
                omcVar.b = false;
                omcVar.f.c.setAllowDrawCursor(true);
                break;
            case 24:
                mqc mqcVar = (mqc) ((un2) obj).b;
                mqcVar.G = true;
                mqcVar.invalidate();
                break;
            case 25:
                gtc gtcVar = (gtc) obj;
                gtcVar.K = false;
                gtcVar.setEnabled(true);
                ftc ftcVar = gtcVar.E;
                if (ftcVar != null) {
                    ftcVar.a(1.0f);
                }
                gtcVar.invalidate();
                break;
            case 26:
                wtc wtcVar = (wtc) obj;
                wtcVar.i = false;
                wtcVar.l.setAlpha(35);
                wtcVar.k.setAlpha(uv7.m1);
                wtcVar.j.setAlpha(35);
                wtcVar.c();
                break;
            case 27:
                iuc iucVar = ((guc) obj).c;
                iucVar.P = false;
                iucVar.requestLayout();
                break;
            case 28:
                vwc vwcVar = (vwc) obj;
                vwcVar.O = 0.0f;
                vwcVar.P = 0.0f;
                uwc uwcVar = vwcVar.d;
                uwcVar.setScaleX(vwcVar.U);
                uwcVar.setScaleY(vwcVar.U);
                TextureView textureView = vwcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(vwcVar.V);
                    textureView.setScaleY(vwcVar.V);
                }
                vwcVar.setTranslationY(0.0f);
                vwcVar.setTranslationX(0.0f);
                vwcVar.a0 = vwcVar.W;
                vwcVar.c0 = null;
                break;
            case 29:
                ywc ywcVar = (ywc) obj;
                ywcVar.R = ywcVar.Q ? 1.0f : 0.0f;
                ywcVar.a(ywcVar.S, ywcVar.T);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                pn9 pn9Var = (pn9) this.b;
                gb9 gb9Var = ((hgb) ((ArrayList) pn9Var.d).get(pn9Var.c)).c;
                gb9Var.M = 2;
                gb9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
