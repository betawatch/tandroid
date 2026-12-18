// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;
import org.telegram.messenger.voip.OrientationHelper;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class n7d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ n7d(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ((o7d) this.b).c.e();
                cm.N3(((o7d) this.b).a);
                if (((o7d) this.b).getParent() != null) {
                    WindowManager windowManager = (WindowManager) ((o7d) this.b).a.getSystemService("window");
                    ((o7d) this.b).setVisibility(8);
                    try {
                        windowManager.removeView((o7d) this.b);
                    } catch (Exception unused) {
                    }
                    OrientationHelper.cameraRotationDisabled = false;
                    break;
                }
                break;
            case 1:
                u7d u7dVar = (u7d) this.b;
                AnimatorSet animatorSet = u7dVar.U;
                u7dVar.N = false;
                u7dVar.a0.e = false;
                if (u7dVar.b0 && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                u7dVar.c();
                break;
            case 2:
                ((c8d) this.b).e.setVisibility(8);
                break;
            case 3:
                ((aad) this.b).o();
                break;
            case 4:
                vbd vbdVar = (vbd) this.b;
                if (vbdVar.V0 == animator) {
                    vbdVar.V0 = null;
                    break;
                }
                break;
            case 5:
                tbd tbdVar = (tbd) this.b;
                tbdVar.n = false;
                tbdVar.r = null;
                tbdVar.c.setLayerType(0, null);
                break;
            case 6:
                bcd bcdVar = (bcd) this.b;
                bcdVar.R = 0.0f;
                bcdVar.S = 0.0f;
                bcdVar.f0 = null;
                break;
            case 7:
                add addVar = (add) this.b;
                addVar.M = null;
                addVar.m0 = 1.0f;
                addVar.l0 = 0.0f;
                addVar.k0 = 0.0f;
                addVar.b();
                break;
            case 8:
                ped pedVar = (ped) this.b;
                EditTextBoldCursor editTextBoldCursor = pedVar.b;
                if (pedVar.s == animator) {
                    pedVar.s = null;
                    pedVar.a.setVisibility(pedVar.H ? 4 : 0);
                    editTextBoldCursor.setVisibility(pedVar.H ? 0 : 4);
                    if (pedVar.H && !pedVar.I) {
                        editTextBoldCursor.requestFocus();
                        cm.H3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 9:
                efd efdVar = (efd) this.b;
                efdVar.n = null;
                efdVar.d.setVisibility(efdVar.x ? 4 : 0);
                efdVar.f.setVisibility(efdVar.y ? 0 : 4);
                break;
            case 10:
                ((vjd) this.b).i0 = null;
                break;
            case 11:
                ((wkd) ((rv) this.b).b).c.setVisibility(4);
                break;
            default:
                ((fpd) this.b).O = null;
                break;
        }
    }
}
