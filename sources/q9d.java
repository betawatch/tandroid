// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class q9d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q9d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                r9d r9dVar = (r9d) this.b;
                r9dVar.R = 0.0f;
                r9dVar.S = 0.0f;
                p9d p9dVar = r9dVar.d;
                p9dVar.setScaleX(r9dVar.a0);
                p9dVar.setScaleY(r9dVar.a0);
                TextureView textureView = r9dVar.e;
                if (textureView != null) {
                    textureView.setScaleX(r9dVar.b0);
                    textureView.setScaleY(r9dVar.b0);
                }
                r9dVar.setTranslationY(0.0f);
                r9dVar.setTranslationX(0.0f);
                r9dVar.d0 = r9dVar.c0;
                r9dVar.f0 = null;
                break;
            case 1:
                u9d u9dVar = (u9d) this.b;
                u9dVar.U = u9dVar.T ? 1.0f : 0.0f;
                u9dVar.a(u9dVar.V, u9dVar.W);
                break;
            case 2:
                ((aad) this.b).c.e();
                cn.O3(((aad) this.b).a);
                if (((aad) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((aad) this.b).a.getSystemService("window");
                    ((aad) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((aad) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 3:
                gad gadVar = (gad) this.b;
                AnimatorSet animatorSet = gadVar.U;
                gadVar.N = false;
                gadVar.a0.e = false;
                if (gadVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                gadVar.c();
                break;
            case 4:
                ((oad) this.b).e.setVisibility(8);
                break;
            case 5:
                ((mcd) this.b).o();
                break;
            case 6:
                ied iedVar = (ied) this.b;
                if (iedVar.V0 == animator) {
                    iedVar.V0 = null;
                    break;
                }
                break;
            case 7:
                ged gedVar = (ged) this.b;
                gedVar.n = false;
                gedVar.r = null;
                gedVar.c.setLayerType(0, null);
                break;
            case 8:
                oed oedVar = (oed) this.b;
                oedVar.R = 0.0f;
                oedVar.S = 0.0f;
                oedVar.f0 = null;
                break;
            case 9:
                ofd ofdVar = (ofd) this.b;
                ofdVar.M = null;
                ofdVar.m0 = 1.0f;
                ofdVar.l0 = 0.0f;
                ofdVar.k0 = 0.0f;
                ofdVar.b();
                break;
            case 10:
                chd chdVar = (chd) this.b;
                EditTextBoldCursor editTextBoldCursor = chdVar.b;
                if (chdVar.s == animator) {
                    chdVar.s = null;
                    chdVar.a.setVisibility(chdVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(chdVar.H ? 0 : 4);
                    if (chdVar.H && !chdVar.I) {
                        editTextBoldCursor.requestFocus();
                        cn.I3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 11:
                shd shdVar = (shd) this.b;
                shdVar.n = null;
                shdVar.d.setVisibility(shdVar.x ? 4 : 0);
                shdVar.f.setVisibility(shdVar.y ? 0 : 4);
                break;
            case 12:
                ((kmd) this.b).i0 = null;
                break;
            case 13:
                ((lnd) ((rw) this.b).b).c.setVisibility(4);
                break;
            default:
                ((urd) this.b).O = null;
                break;
        }
    }
}
