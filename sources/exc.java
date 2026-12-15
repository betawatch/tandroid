// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class exc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ exc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ((fxc) this.b).c.e();
                bm.N3(((fxc) this.b).a);
                if (((fxc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((fxc) this.b).a.getSystemService("window");
                    ((fxc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((fxc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 1:
                lxc lxcVar = (lxc) this.b;
                AnimatorSet animatorSet = lxcVar.R;
                lxcVar.K = false;
                lxcVar.U.e = false;
                if (lxcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                lxcVar.c();
                break;
            case 2:
                ((txc) this.b).e.setVisibility(8);
                break;
            case 3:
                ((qzc) this.b).o();
                break;
            case 4:
                m1d m1dVar = (m1d) this.b;
                if (m1dVar.S0 == animator) {
                    m1dVar.S0 = null;
                    break;
                }
                break;
            case 5:
                k1d k1dVar = (k1d) this.b;
                k1dVar.n = false;
                k1dVar.r = null;
                k1dVar.c.setLayerType(0, null);
                break;
            case 6:
                s1d s1dVar = (s1d) this.b;
                s1dVar.O = 0.0f;
                s1dVar.P = 0.0f;
                s1dVar.c0 = null;
                break;
            case 7:
                t2d t2dVar = (t2d) this.b;
                t2dVar.J = null;
                t2dVar.j0 = 1.0f;
                t2dVar.i0 = 0.0f;
                t2dVar.h0 = 0.0f;
                t2dVar.b();
                break;
            case 8:
                g4d g4dVar = (g4d) this.b;
                EditTextBoldCursor editTextBoldCursor = g4dVar.b;
                if (g4dVar.s == animator) {
                    g4dVar.s = null;
                    g4dVar.a.setVisibility(g4dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(g4dVar.E ? 0 : 4);
                    if (g4dVar.E && !g4dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 9:
                w4d w4dVar = (w4d) this.b;
                w4dVar.n = null;
                w4dVar.d.setVisibility(w4dVar.x ? 4 : 0);
                w4dVar.f.setVisibility(w4dVar.y ? 0 : 4);
                break;
            case 10:
                ((o9d) this.b).f0 = null;
                break;
            case 11:
                ((pad) ((pv) this.b).b).c.setVisibility(4);
                break;
            default:
                ((ued) this.b).L = null;
                break;
        }
    }
}
