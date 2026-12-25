// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.TextureView;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class e8d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e8d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                f8d f8dVar = (f8d) this.b;
                f8dVar.R = 0.0f;
                f8dVar.S = 0.0f;
                d8d d8dVar = f8dVar.d;
                d8dVar.setScaleX(f8dVar.a0);
                d8dVar.setScaleY(f8dVar.a0);
                TextureView textureView = f8dVar.e;
                if (textureView != null) {
                    textureView.setScaleX(f8dVar.b0);
                    textureView.setScaleY(f8dVar.b0);
                }
                f8dVar.setTranslationY(0.0f);
                f8dVar.setTranslationX(0.0f);
                f8dVar.d0 = f8dVar.c0;
                f8dVar.f0 = null;
                break;
            case 1:
                i8d i8dVar = (i8d) this.b;
                i8dVar.U = i8dVar.T ? 1.0f : 0.0f;
                i8dVar.a(i8dVar.V, i8dVar.W);
                break;
            case 2:
                ((o8d) this.b).c.e();
                cn.O3(((o8d) this.b).a);
                if (((o8d) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((o8d) this.b).a.getSystemService("window");
                    ((o8d) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((o8d) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 3:
                u8d u8dVar = (u8d) this.b;
                AnimatorSet animatorSet = u8dVar.U;
                u8dVar.N = false;
                u8dVar.a0.e = false;
                if (u8dVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                u8dVar.c();
                break;
            case 4:
                ((c9d) this.b).e.setVisibility(8);
                break;
            case 5:
                ((cbd) this.b).o();
                break;
            case 6:
                ycd ycdVar = (ycd) this.b;
                if (ycdVar.V0 == animator) {
                    ycdVar.V0 = null;
                    break;
                }
                break;
            case 7:
                wcd wcdVar = (wcd) this.b;
                wcdVar.n = false;
                wcdVar.r = null;
                wcdVar.c.setLayerType(0, null);
                break;
            case 8:
                edd eddVar = (edd) this.b;
                eddVar.R = 0.0f;
                eddVar.S = 0.0f;
                eddVar.f0 = null;
                break;
            case 9:
                ded dedVar = (ded) this.b;
                dedVar.M = null;
                dedVar.m0 = 1.0f;
                dedVar.l0 = 0.0f;
                dedVar.k0 = 0.0f;
                dedVar.b();
                break;
            case 10:
                ufd ufdVar = (ufd) this.b;
                EditTextBoldCursor editTextBoldCursor = ufdVar.b;
                if (ufdVar.s == animator) {
                    ufdVar.s = null;
                    ufdVar.a.setVisibility(ufdVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(ufdVar.H ? 0 : 4);
                    if (ufdVar.H && !ufdVar.I) {
                        editTextBoldCursor.requestFocus();
                        cn.I3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 11:
                jgd jgdVar = (jgd) this.b;
                jgdVar.n = null;
                jgdVar.d.setVisibility(jgdVar.x ? 4 : 0);
                jgdVar.f.setVisibility(jgdVar.y ? 0 : 4);
                break;
            case 12:
                ((bld) this.b).i0 = null;
                break;
            case 13:
                ((dmd) ((rw) this.b).b).c.setVisibility(4);
                break;
            default:
                ((lqd) this.b).O = null;
                break;
        }
    }
}
