// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class kfb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kfb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                lfb lfbVar = (lfb) this.b;
                lfbVar.setTranslationY(0.0f);
                lfbVar.d = null;
                break;
            case 1:
                ((dkb) this.b).e = false;
                break;
            case 2:
                ((nsb) this.b).setVisibility(4);
                break;
            case 3:
                mwb mwbVar = ((bwb) this.b).a;
                if (!mwbVar.r1.b()) {
                    mwbVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 4:
                super.onAnimationEnd(animator);
                wn3 wn3Var = (wn3) ((gb) this.b).b;
                ((owb) wn3Var.b).getTransitionParams().e();
                ((owb) wn3Var.b).getTransitionParams().h = false;
                ((owb) wn3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 5:
                ((k3c) this.b).setVisibility(8);
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((u3c) this.b).d = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((p5c) this.b).setScrollEnabled(true);
                break;
            case 8:
                po4 po4Var = ((e7c) this.b).f;
                po4Var.setScaleX(1.0f);
                po4Var.setScaleY(1.0f);
                po4Var.invalidate();
                break;
            case 9:
                i7c i7cVar = (i7c) this.b;
                i7cVar.M = 1.0f;
                i7cVar.h.invalidate();
                break;
            case 10:
                ((j8c) this.b).P = null;
                break;
            case 11:
                ((bcc) this.b).M = null;
                break;
            case 12:
                pdc pdcVar = ((odc) this.b).d;
                if (animator.equals(pdcVar.L)) {
                    pdcVar.L = null;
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
                kgc kgcVar = (kgc) this.b;
                if (kgcVar.a.getTag() == null) {
                    kgcVar.a.setVisibility(4);
                    break;
                }
                break;
            case 15:
                super.onAnimationEnd(animator);
                whc whcVar = (whc) this.b;
                whcVar.b = 0.0f;
                whcVar.setTranslationY(0.0f);
                whcVar.a = null;
                break;
            case 16:
                dic dicVar = (dic) this.b;
                dicVar.d = null;
                dicVar.a = null;
                dicVar.b = false;
                dicVar.f.c.setAllowDrawCursor(true);
                break;
            case 17:
                amc amcVar = (amc) ((an2) this.b).b;
                amcVar.G = true;
                amcVar.invalidate();
                break;
            case 18:
                voc vocVar = (voc) this.b;
                vocVar.K = false;
                vocVar.setEnabled(true);
                uoc uocVar = vocVar.E;
                if (uocVar != null) {
                    uocVar.a(1.0f);
                }
                vocVar.invalidate();
                break;
            case 19:
                mpc mpcVar = (mpc) this.b;
                mpcVar.i = false;
                mpcVar.l.setAlpha(35);
                mpcVar.k.setAlpha(es7.m1);
                mpcVar.j.setAlpha(35);
                mpcVar.c();
                break;
            case 20:
                xpc xpcVar = ((vpc) this.b).c;
                xpcVar.P = false;
                xpcVar.requestLayout();
                break;
            case 21:
                ksc kscVar = (ksc) this.b;
                kscVar.O = 0.0f;
                kscVar.P = 0.0f;
                jsc jscVar = kscVar.d;
                jscVar.setScaleX(kscVar.U);
                jscVar.setScaleY(kscVar.U);
                TextureView textureView = kscVar.e;
                if (textureView != null) {
                    textureView.setScaleX(kscVar.V);
                    textureView.setScaleY(kscVar.V);
                }
                kscVar.setTranslationY(0.0f);
                kscVar.setTranslationX(0.0f);
                kscVar.a0 = kscVar.W;
                kscVar.c0 = null;
                break;
            case 22:
                nsc nscVar = (nsc) this.b;
                nscVar.R = nscVar.Q ? 1.0f : 0.0f;
                nscVar.a(nscVar.S, nscVar.T);
                break;
            case 23:
                ((tsc) this.b).c.e();
                pl.M3(((tsc) this.b).a);
                if (((tsc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((tsc) this.b).a.getSystemService("window");
                    ((tsc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((tsc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 24:
                zsc zscVar = (zsc) this.b;
                AnimatorSet animatorSet = zscVar.R;
                zscVar.K = false;
                zscVar.U.e = false;
                if (zscVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                zscVar.c();
                break;
            case 25:
                ((htc) this.b).e.setVisibility(8);
                break;
            case 26:
                ((dvc) this.b).f();
                break;
            case 27:
                ywc ywcVar = (ywc) this.b;
                if (ywcVar.S0 == animator) {
                    ywcVar.S0 = null;
                    break;
                }
                break;
            case 28:
                wwc wwcVar = (wwc) this.b;
                wwcVar.n = false;
                wwcVar.r = null;
                wwcVar.c.setLayerType(0, null);
                break;
            default:
                fxc fxcVar = (fxc) this.b;
                fxcVar.O = 0.0f;
                fxcVar.P = 0.0f;
                fxcVar.c0 = null;
                break;
        }
    }
}
