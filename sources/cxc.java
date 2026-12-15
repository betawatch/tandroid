// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cxc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cxc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ((dxc) this.b).c.e();
                bm.N3(((dxc) this.b).a);
                if (((dxc) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((dxc) this.b).a.getSystemService("window");
                    ((dxc) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((dxc) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 1:
                jxc jxcVar = (jxc) this.b;
                AnimatorSet animatorSet = jxcVar.R;
                jxcVar.K = false;
                jxcVar.U.e = false;
                if (jxcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                jxcVar.c();
                break;
            case 2:
                ((rxc) this.b).e.setVisibility(8);
                break;
            case 3:
                ((ozc) this.b).o();
                break;
            case 4:
                k1d k1dVar = (k1d) this.b;
                if (k1dVar.S0 == animator) {
                    k1dVar.S0 = null;
                    break;
                }
                break;
            case 5:
                i1d i1dVar = (i1d) this.b;
                i1dVar.n = false;
                i1dVar.r = null;
                i1dVar.c.setLayerType(0, null);
                break;
            case 6:
                q1d q1dVar = (q1d) this.b;
                q1dVar.O = 0.0f;
                q1dVar.P = 0.0f;
                q1dVar.c0 = null;
                break;
            case 7:
                q2d q2dVar = (q2d) this.b;
                q2dVar.J = null;
                q2dVar.j0 = 1.0f;
                q2dVar.i0 = 0.0f;
                q2dVar.h0 = 0.0f;
                q2dVar.b();
                break;
            case 8:
                e4d e4dVar = (e4d) this.b;
                EditTextBoldCursor editTextBoldCursor = e4dVar.b;
                if (e4dVar.s == animator) {
                    e4dVar.s = null;
                    e4dVar.a.setVisibility(e4dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(e4dVar.E ? 0 : 4);
                    if (e4dVar.E && !e4dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 9:
                u4d u4dVar = (u4d) this.b;
                u4dVar.n = null;
                u4dVar.d.setVisibility(u4dVar.x ? 4 : 0);
                u4dVar.f.setVisibility(u4dVar.y ? 0 : 4);
                break;
            case 10:
                ((m9d) this.b).f0 = null;
                break;
            case 11:
                ((nad) ((pv) this.b).b).c.setVisibility(4);
                break;
            default:
                ((sed) this.b).L = null;
                break;
        }
    }
}
