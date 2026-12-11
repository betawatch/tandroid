// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ocb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ocb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                adb adbVar = (adb) this.b;
                adbVar.s1.setVisibility(8);
                adbVar.v1.setImageDrawable(null);
                break;
            case 1:
                int i = 0;
                while (true) {
                    v85[] v85VarArr = (v85[]) this.b;
                    if (i >= v85VarArr.length) {
                        break;
                    } else {
                        v85 v85Var = v85VarArr[i];
                        if (v85Var != null) {
                            v85Var.c = false;
                        }
                        i++;
                    }
                }
            case 2:
                super.onAnimationEnd(animator);
                ((kdb) this.b).I = null;
                break;
            case 3:
            default:
                super.onAnimationEnd(animator);
                break;
            case 4:
                ofb ofbVar = (ofb) this.b;
                ofbVar.J = false;
                ofbVar.I = 0.0f;
                ofbVar.invalidate();
                ofbVar.requestLayout();
                ofbVar.L.requestLayout();
                break;
            case 5:
                ((zhb) this.b).O = false;
                break;
            case 6:
                xhb xhbVar = (xhb) this.b;
                xhbVar.setTranslationY(0.0f);
                xhbVar.d = null;
                break;
            case 7:
                ((qmb) this.b).e = false;
                break;
            case 8:
                ((zub) this.b).setVisibility(4);
                break;
            case 9:
                zyb zybVar = ((oyb) this.b).a;
                if (!zybVar.r1.b()) {
                    zybVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 10:
                super.onAnimationEnd(animator);
                do3 do3Var = (do3) ((ib) this.b).b;
                ((bzb) do3Var.b).getTransitionParams().e();
                ((bzb) do3Var.b).getTransitionParams().h = false;
                ((bzb) do3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 11:
                ((t5c) this.b).setVisibility(8);
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((d6c) this.b).d = null;
                break;
            case 13:
                super.onAnimationEnd(animator);
                ((x7c) this.b).setScrollEnabled(true);
                break;
            case 14:
                cp4 cp4Var = ((m9c) this.b).f;
                cp4Var.setScaleX(1.0f);
                cp4Var.setScaleY(1.0f);
                cp4Var.invalidate();
                break;
            case 15:
                q9c q9cVar = (q9c) this.b;
                q9cVar.M = 1.0f;
                q9cVar.h.invalidate();
                break;
            case 16:
                ((rac) this.b).P = null;
                break;
            case 17:
                ((kec) this.b).M = null;
                break;
            case 18:
                UndoView undoView = (UndoView) this.b;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 19:
                qic qicVar = (qic) this.b;
                if (qicVar.a.getTag() == null) {
                    qicVar.a.setVisibility(4);
                    break;
                }
                break;
            case 20:
                super.onAnimationEnd(animator);
                bkc bkcVar = (bkc) this.b;
                bkcVar.b = 0.0f;
                bkcVar.setTranslationY(0.0f);
                bkcVar.a = null;
                break;
            case 21:
                jkc jkcVar = (jkc) this.b;
                jkcVar.d = null;
                jkcVar.a = null;
                jkcVar.b = false;
                jkcVar.f.c.setAllowDrawCursor(true);
                break;
            case 22:
                hoc hocVar = (hoc) ((in2) this.b).b;
                hocVar.G = true;
                hocVar.invalidate();
                break;
            case 23:
                brc brcVar = (brc) this.b;
                brcVar.K = false;
                brcVar.setEnabled(true);
                arc arcVar = brcVar.E;
                if (arcVar != null) {
                    arcVar.a(1.0f);
                }
                brcVar.invalidate();
                break;
            case 24:
                rrc rrcVar = (rrc) this.b;
                rrcVar.i = false;
                rrcVar.l.setAlpha(35);
                rrcVar.k.setAlpha(ru7.m1);
                rrcVar.j.setAlpha(35);
                rrcVar.c();
                break;
            case 25:
                dsc dscVar = ((bsc) this.b).c;
                dscVar.P = false;
                dscVar.requestLayout();
                break;
            case 26:
                puc pucVar = (puc) this.b;
                pucVar.O = 0.0f;
                pucVar.P = 0.0f;
                ouc oucVar = pucVar.d;
                oucVar.setScaleX(pucVar.U);
                oucVar.setScaleY(pucVar.U);
                TextureView textureView = pucVar.e;
                if (textureView != null) {
                    textureView.setScaleX(pucVar.V);
                    textureView.setScaleY(pucVar.V);
                }
                pucVar.setTranslationY(0.0f);
                pucVar.setTranslationX(0.0f);
                pucVar.a0 = pucVar.W;
                pucVar.c0 = null;
                break;
            case 27:
                suc sucVar = (suc) this.b;
                sucVar.R = sucVar.Q ? 1.0f : 0.0f;
                sucVar.a(sucVar.S, sucVar.T);
                break;
            case 28:
                ((yuc) this.b).c.e();
                am.N3(((yuc) this.b).a);
                if (((yuc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((yuc) this.b).a.getSystemService("window");
                    ((yuc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((yuc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 29:
                evc evcVar = (evc) this.b;
                AnimatorSet animatorSet = evcVar.R;
                evcVar.K = false;
                evcVar.U.e = false;
                if (evcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                evcVar.c();
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 3:
                super.onAnimationStart(animator);
                fm9 fm9Var = (fm9) this.b;
                z99 z99Var = ((peb) ((ArrayList) fm9Var.d).get(fm9Var.c)).c;
                z99Var.M = 2;
                z99Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
