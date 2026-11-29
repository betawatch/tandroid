// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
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
                pcb pcbVar = (pcb) this.b;
                pcbVar.setTranslationY(0.0f);
                pcbVar.d = null;
                break;
            case 1:
                ((hhb) this.b).e = false;
                break;
            case 2:
                ((qpb) this.b).setVisibility(4);
                break;
            case 3:
                stb stbVar = ((htb) this.b).a;
                if (!stbVar.r1.a()) {
                    stbVar.T1.setVisibility(8);
                    break;
                }
                break;
            case 4:
                super.onAnimationEnd(animator);
                fn3 fn3Var = (fn3) ((gb) this.b).b;
                ((utb) fn3Var.b).getTransitionParams().e();
                ((utb) fn3Var.b).getTransitionParams().h = false;
                ((utb) fn3Var.b).getTransitionParams().L1 = 1.0f;
                break;
            case 5:
                ((m0c) this.b).setVisibility(8);
                break;
            case 6:
                super.onAnimationEnd(animator);
                ((w0c) this.b).d = null;
                break;
            case 7:
                super.onAnimationEnd(animator);
                ((s2c) this.b).setScrollEnabled(true);
                break;
            case 8:
                zc zcVar = ((h4c) this.b).f;
                zcVar.setScaleX(1.0f);
                zcVar.setScaleY(1.0f);
                zcVar.invalidate();
                break;
            case 9:
                l4c l4cVar = (l4c) this.b;
                l4cVar.M = 1.0f;
                l4cVar.h.invalidate();
                break;
            case 10:
                ((m5c) this.b).L = null;
                break;
            case 11:
                ((e9c) this.b).M = null;
                break;
            case 12:
                rac racVar = ((qac) this.b).d;
                if (animator.equals(racVar.L)) {
                    racVar.L = null;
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
                mdc mdcVar = (mdc) this.b;
                if (mdcVar.a.getTag() == null) {
                    mdcVar.a.setVisibility(4);
                    break;
                }
                break;
            case 15:
                super.onAnimationEnd(animator);
                xec xecVar = (xec) this.b;
                xecVar.b = 0.0f;
                xecVar.setTranslationY(0.0f);
                xecVar.a = null;
                break;
            case 16:
                efc efcVar = (efc) this.b;
                efcVar.d = null;
                efcVar.a = null;
                efcVar.b = false;
                efcVar.f.c.setAllowDrawCursor(true);
                break;
            case 17:
                ajc ajcVar = (ajc) ((pm2) this.b).b;
                ajcVar.G = true;
                ajcVar.invalidate();
                break;
            case 18:
                wlc wlcVar = (wlc) this.b;
                wlcVar.K = false;
                wlcVar.setEnabled(true);
                vlc vlcVar = wlcVar.E;
                if (vlcVar != null) {
                    vlcVar.a(1.0f);
                }
                wlcVar.invalidate();
                break;
            case 19:
                mmc mmcVar = (mmc) this.b;
                mmcVar.i = false;
                mmcVar.l.setAlpha(35);
                mmcVar.k.setAlpha(op7.m1);
                mmcVar.j.setAlpha(35);
                mmcVar.c();
                break;
            case 20:
                wmc wmcVar = ((umc) this.b).c;
                wmcVar.P = false;
                wmcVar.requestLayout();
                break;
            case 21:
                kpc kpcVar = (kpc) this.b;
                kpcVar.O = 0.0f;
                kpcVar.P = 0.0f;
                jpc jpcVar = kpcVar.d;
                jpcVar.setScaleX(kpcVar.U);
                jpcVar.setScaleY(kpcVar.U);
                TextureView textureView = kpcVar.e;
                if (textureView != null) {
                    textureView.setScaleX(kpcVar.V);
                    textureView.setScaleY(kpcVar.V);
                }
                kpcVar.setTranslationY(0.0f);
                kpcVar.setTranslationX(0.0f);
                kpcVar.a0 = kpcVar.W;
                kpcVar.c0 = null;
                break;
            case 22:
                npc npcVar = (npc) this.b;
                npcVar.R = npcVar.Q ? 1.0f : 0.0f;
                npcVar.a(npcVar.S, npcVar.T);
                break;
            case 23:
                ((tpc) this.b).c.e();
                hm.K3(((tpc) this.b).a);
                if (((tpc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((tpc) this.b).a.getSystemService("window");
                    ((tpc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((tpc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 24:
                zpc zpcVar = (zpc) this.b;
                AnimatorSet animatorSet = zpcVar.R;
                zpcVar.K = false;
                zpcVar.U.e = false;
                if (zpcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                zpcVar.c();
                break;
            case 25:
                ((hqc) this.b).e.setVisibility(8);
                break;
            case 26:
                ((dsc) this.b).f();
                break;
            case 27:
                ytc ytcVar = (ytc) this.b;
                if (ytcVar.N0 == animator) {
                    ytcVar.N0 = null;
                    break;
                }
                break;
            case 28:
                wtc wtcVar = (wtc) this.b;
                wtcVar.n = false;
                wtcVar.r = null;
                wtcVar.c.setLayerType(0, null);
                break;
            default:
                euc eucVar = (euc) this.b;
                eucVar.O = 0.0f;
                eucVar.P = 0.0f;
                eucVar.c0 = null;
                break;
        }
    }
}
