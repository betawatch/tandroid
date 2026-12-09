// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.TextureView;
import android.view.WindowManager;
import java.util.ArrayList;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tcb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tcb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                fdb fdbVar = (fdb) this.b;
                fdbVar.s1.setVisibility(8);
                fdbVar.v1.setImageDrawable(null);
                break;
            case 1:
                int i = 0;
                while (true) {
                    w85[] w85VarArr = (w85[]) this.b;
                    if (i >= w85VarArr.length) {
                        break;
                    } else {
                        w85 w85Var = w85VarArr[i];
                        if (w85Var != null) {
                            w85Var.c = false;
                        }
                        i++;
                    }
                }
            case 2:
                super.onAnimationEnd(animator);
                ((pdb) this.b).I = null;
                break;
            case 3:
            default:
                super.onAnimationEnd(animator);
                break;
            case 4:
                tfb tfbVar = (tfb) this.b;
                tfbVar.J = false;
                tfbVar.I = 0.0f;
                tfbVar.invalidate();
                tfbVar.requestLayout();
                tfbVar.L.requestLayout();
                break;
            case 5:
                ((fib) this.b).O = false;
                break;
            case 6:
                dib dibVar = (dib) this.b;
                dibVar.setTranslationY(0.0f);
                dibVar.d = null;
                break;
            case 7:
                ((umb) this.b).e = false;
                break;
            case 8:
                ((dvb) this.b).setVisibility(4);
                break;
            case 9:
                dzb dzbVar = ((syb) this.b).a;
                if (!dzbVar.r1.b()) {
                    dzbVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 10:
                super.onAnimationEnd(animator);
                eo3 eo3Var = (eo3) ((jb) this.b).b;
                ((fzb) eo3Var.b).getTransitionParams().e();
                ((fzb) eo3Var.b).getTransitionParams().h = false;
                ((fzb) eo3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 11:
                ((z5c) this.b).setVisibility(8);
                break;
            case 12:
                super.onAnimationEnd(animator);
                ((j6c) this.b).d = null;
                break;
            case 13:
                super.onAnimationEnd(animator);
                ((d8c) this.b).setScrollEnabled(true);
                break;
            case 14:
                ep4 ep4Var = ((s9c) this.b).f;
                ep4Var.setScaleX(1.0f);
                ep4Var.setScaleY(1.0f);
                ep4Var.invalidate();
                break;
            case 15:
                w9c w9cVar = (w9c) this.b;
                w9cVar.M = 1.0f;
                w9cVar.h.invalidate();
                break;
            case 16:
                ((xac) this.b).P = null;
                break;
            case 17:
                ((pec) this.b).M = null;
                break;
            case 18:
                fgc fgcVar = ((egc) this.b).d;
                if (animator.equals(fgcVar.L)) {
                    fgcVar.L = null;
                    break;
                }
                break;
            case 19:
                UndoView undoView = (UndoView) this.b;
                undoView.setVisibility(4);
                undoView.setScaleX(1.0f);
                undoView.setScaleY(1.0f);
                undoView.setAlpha(1.0f);
                break;
            case 20:
                ajc ajcVar = (ajc) this.b;
                if (ajcVar.a.getTag() == null) {
                    ajcVar.a.setVisibility(4);
                    break;
                }
                break;
            case 21:
                super.onAnimationEnd(animator);
                lkc lkcVar = (lkc) this.b;
                lkcVar.b = 0.0f;
                lkcVar.setTranslationY(0.0f);
                lkcVar.a = null;
                break;
            case 22:
                skc skcVar = (skc) this.b;
                skcVar.d = null;
                skcVar.a = null;
                skcVar.b = false;
                skcVar.f.c.setAllowDrawCursor(true);
                break;
            case 23:
                roc rocVar = (roc) ((in2) this.b).b;
                rocVar.G = true;
                rocVar.invalidate();
                break;
            case 24:
                lrc lrcVar = (lrc) this.b;
                lrcVar.K = false;
                lrcVar.setEnabled(true);
                krc krcVar = lrcVar.E;
                if (krcVar != null) {
                    krcVar.a(1.0f);
                }
                lrcVar.invalidate();
                break;
            case 25:
                bsc bscVar = (bsc) this.b;
                bscVar.i = false;
                bscVar.l.setAlpha(35);
                bscVar.k.setAlpha(dv7.m1);
                bscVar.j.setAlpha(35);
                bscVar.c();
                break;
            case 26:
                msc mscVar = ((ksc) this.b).c;
                mscVar.P = false;
                mscVar.requestLayout();
                break;
            case 27:
                yuc yucVar = (yuc) this.b;
                yucVar.O = 0.0f;
                yucVar.P = 0.0f;
                xuc xucVar = yucVar.d;
                xucVar.setScaleX(yucVar.U);
                xucVar.setScaleY(yucVar.U);
                TextureView textureView = yucVar.e;
                if (textureView != null) {
                    textureView.setScaleX(yucVar.V);
                    textureView.setScaleY(yucVar.V);
                }
                yucVar.setTranslationY(0.0f);
                yucVar.setTranslationX(0.0f);
                yucVar.a0 = yucVar.W;
                yucVar.c0 = null;
                break;
            case 28:
                bvc bvcVar = (bvc) this.b;
                bvcVar.R = bvcVar.Q ? 1.0f : 0.0f;
                bvcVar.a(bvcVar.S, bvcVar.T);
                break;
            case 29:
                ((hvc) this.b).c.e();
                bm.N3(((hvc) this.b).a);
                if (((hvc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((hvc) this.b).a.getSystemService("window");
                    ((hvc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((hvc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 3:
                super.onAnimationStart(animator);
                nm9 nm9Var = (nm9) this.b;
                ia9 ia9Var = ((ueb) ((ArrayList) nm9Var.d).get(nm9Var.c)).c;
                ia9Var.M = 2;
                ia9Var.start();
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
