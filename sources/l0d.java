// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class l0d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l0d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ((m0d) this.b).c.e();
                bm.O3(((m0d) this.b).a);
                if (((m0d) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((m0d) this.b).a.getSystemService("window");
                    ((m0d) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((m0d) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 1:
                s0d s0dVar = (s0d) this.b;
                AnimatorSet animatorSet = s0dVar.R;
                s0dVar.K = false;
                s0dVar.U.e = false;
                if (s0dVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                s0dVar.c();
                break;
            case 2:
                ((a1d) this.b).e.setVisibility(8);
                break;
            case 3:
                ((x2d) this.b).o();
                break;
            case 4:
                s4d s4dVar = (s4d) this.b;
                if (s4dVar.S0 == animator) {
                    s4dVar.S0 = null;
                    break;
                }
                break;
            case 5:
                q4d q4dVar = (q4d) this.b;
                q4dVar.n = false;
                q4dVar.r = null;
                q4dVar.c.setLayerType(0, null);
                break;
            case 6:
                y4d y4dVar = (y4d) this.b;
                y4dVar.O = 0.0f;
                y4dVar.P = 0.0f;
                y4dVar.c0 = null;
                break;
            case 7:
                y5d y5dVar = (y5d) this.b;
                y5dVar.J = null;
                y5dVar.j0 = 1.0f;
                y5dVar.i0 = 0.0f;
                y5dVar.h0 = 0.0f;
                y5dVar.b();
                break;
            case 8:
                m7d m7dVar = (m7d) this.b;
                EditTextBoldCursor editTextBoldCursor = m7dVar.b;
                if (m7dVar.s == animator) {
                    m7dVar.s = null;
                    m7dVar.a.setVisibility(m7dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(m7dVar.E ? 0 : 4);
                    if (m7dVar.E && !m7dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.I3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 9:
                d8d d8dVar = (d8d) this.b;
                d8dVar.n = null;
                d8dVar.d.setVisibility(d8dVar.x ? 4 : 0);
                d8dVar.f.setVisibility(d8dVar.y ? 0 : 4);
                break;
            case 10:
                ((tcd) this.b).f0 = null;
                break;
            case 11:
                ((vdd) ((pv) this.b).b).c.setVisibility(4);
                break;
            default:
                ((eid) this.b).L = null;
                break;
        }
    }
}
