// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import java.util.ArrayList;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class hcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                qcb qcbVar = (qcb) obj;
                qcbVar.setCategoriesShownT(((Float) qcbVar.y3.getAnimatedValue()).floatValue());
                qcbVar.y3 = null;
                break;
            case 1:
                peb pebVar = (peb) obj;
                pebVar.s1.setVisibility(8);
                pebVar.v1.setImageDrawable(null);
                break;
            case 2:
                int i = 0;
                while (true) {
                    o95[] o95VarArr = (o95[]) obj;
                    if (i >= o95VarArr.length) {
                        break;
                    } else {
                        o95 o95Var = o95VarArr[i];
                        if (o95Var != null) {
                            o95Var.c = false;
                        }
                        i++;
                    }
                }
            case 3:
                super.onAnimationEnd(animator);
                ((afb) obj).I = null;
                break;
            case 4:
            default:
                super.onAnimationEnd(animator);
                break;
            case 5:
                dhb dhbVar = (dhb) obj;
                dhbVar.J = false;
                dhbVar.I = 0.0f;
                dhbVar.invalidate();
                dhbVar.requestLayout();
                dhbVar.L.requestLayout();
                break;
            case 6:
                ((sjb) obj).O = false;
                break;
            case 7:
                qjb qjbVar = (qjb) obj;
                qjbVar.setTranslationY(0.0f);
                qjbVar.d = null;
                break;
            case 8:
                ((iob) obj).e = false;
                break;
            case 9:
                ((twb) obj).setVisibility(4);
                break;
            case 10:
                tyb tybVar = (tyb) obj;
                if (tybVar.G == animator) {
                    tybVar.G = null;
                    tybVar.x = null;
                    tybVar.E = -1;
                    tybVar.F = 1.0f;
                    tybVar.getTextView().setAlpha(1.0f);
                    tybVar.requestLayout();
                    tybVar.invalidate();
                    break;
                }
                break;
            case 11:
                w0c w0cVar = ((l0c) obj).a;
                if (!w0cVar.r1.a()) {
                    w0cVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 12:
                super.onAnimationEnd(animator);
                qo3 qo3Var = (qo3) ((jb) obj).b;
                ((y0c) qo3Var.b).getTransitionParams().e();
                ((y0c) qo3Var.b).getTransitionParams().h = false;
                ((y0c) qo3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 13:
                ((t7c) obj).setVisibility(8);
                break;
            case 14:
                super.onAnimationEnd(animator);
                ((d8c) obj).d = null;
                break;
            case 15:
                super.onAnimationEnd(animator);
                ((x9c) obj).setScrollEnabled(true);
                break;
            case 16:
                ls1 ls1Var = ((mbc) obj).f;
                ls1Var.setScaleX(1.0f);
                ls1Var.setScaleY(1.0f);
                ls1Var.invalidate();
                break;
            case 17:
                qbc qbcVar = (qbc) obj;
                qbcVar.M = 1.0f;
                qbcVar.h.invalidate();
                break;
            case 18:
                ((rcc) obj).P = null;
                break;
            case 19:
                ((kgc) obj).M = null;
                break;
            case 20:
                UndoView undoView = (UndoView) obj;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 21:
                qkc qkcVar = (qkc) obj;
                if (qkcVar.a.getTag() == null) {
                    qkcVar.a.setVisibility(4);
                    break;
                }
                break;
            case 22:
                super.onAnimationEnd(animator);
                bmc bmcVar = (bmc) obj;
                bmcVar.b = 0.0f;
                bmcVar.setTranslationY(0.0f);
                bmcVar.a = null;
                break;
            case 23:
                jmc jmcVar = (jmc) obj;
                jmcVar.d = null;
                jmcVar.a = null;
                jmcVar.b = false;
                jmcVar.f.c.setAllowDrawCursor(true);
                break;
            case 24:
                iqc iqcVar = (iqc) ((un2) obj).b;
                iqcVar.G = true;
                iqcVar.invalidate();
                break;
            case 25:
                ctc ctcVar = (ctc) obj;
                ctcVar.K = false;
                ctcVar.setEnabled(true);
                btc btcVar = ctcVar.E;
                if (btcVar != null) {
                    btcVar.a(1.0f);
                }
                ctcVar.invalidate();
                break;
            case 26:
                stc stcVar = (stc) obj;
                stcVar.i = false;
                stcVar.l.setAlpha(35);
                stcVar.k.setAlpha(rv7.m1);
                stcVar.j.setAlpha(35);
                stcVar.c();
                break;
            case 27:
                euc eucVar = ((cuc) obj).c;
                eucVar.P = false;
                eucVar.requestLayout();
                break;
            case 28:
                qwc qwcVar = (qwc) obj;
                qwcVar.O = 0.0f;
                qwcVar.P = 0.0f;
                pwc pwcVar = qwcVar.d;
                pwcVar.setScaleX(qwcVar.U);
                pwcVar.setScaleY(qwcVar.U);
                TextureView textureView = qwcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(qwcVar.V);
                    textureView.setScaleY(qwcVar.V);
                }
                qwcVar.setTranslationY(0.0f);
                qwcVar.setTranslationX(0.0f);
                qwcVar.a0 = qwcVar.W;
                qwcVar.c0 = null;
                break;
            case 29:
                twc twcVar = (twc) obj;
                twcVar.R = twcVar.Q ? 1.0f : 0.0f;
                twcVar.a(twcVar.S, twcVar.T);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 4:
                super.onAnimationStart(animator);
                mn9 mn9Var = (mn9) this.b;
                db9 db9Var = ((egb) ((ArrayList) mn9Var.d).get(mn9Var.c)).c;
                db9Var.M = 2;
                db9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
