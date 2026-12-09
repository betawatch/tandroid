// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class mvc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mvc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ovc ovcVar = (ovc) obj;
                AnimatorSet animatorSet = ovcVar.R;
                ovcVar.K = false;
                ovcVar.U.e = false;
                if (ovcVar.V && animatorSet != null) {
                    animatorSet.cancel();
                    animatorSet.start();
                }
                ovcVar.c();
                break;
            case 1:
                ((wvc) obj).e.setVisibility(8);
                break;
            case 2:
                ((txc) obj).f();
                break;
            case 3:
                ozc ozcVar = (ozc) obj;
                if (ozcVar.S0 == animator) {
                    ozcVar.S0 = null;
                    break;
                }
                break;
            case 4:
                mzc mzcVar = (mzc) obj;
                mzcVar.n = false;
                mzcVar.r = null;
                mzcVar.c.setLayerType(0, null);
                break;
            case 5:
                vzc vzcVar = (vzc) obj;
                vzcVar.O = 0.0f;
                vzcVar.P = 0.0f;
                vzcVar.c0 = null;
                break;
            case 6:
                v0d v0dVar = (v0d) obj;
                v0dVar.J = null;
                v0dVar.j0 = 1.0f;
                v0dVar.i0 = 0.0f;
                v0dVar.h0 = 0.0f;
                v0dVar.b();
                break;
            case 7:
                i2d i2dVar = (i2d) obj;
                EditTextBoldCursor editTextBoldCursor = i2dVar.b;
                if (i2dVar.s == animator) {
                    i2dVar.s = null;
                    i2dVar.a.setVisibility(i2dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(i2dVar.E ? 0 : 4);
                    if (i2dVar.E && !i2dVar.F) {
                        editTextBoldCursor.requestFocus();
                        bm.H3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 8:
                z2d z2dVar = (z2d) obj;
                z2dVar.n = null;
                z2dVar.d.setVisibility(z2dVar.x ? 4 : 0);
                z2dVar.f.setVisibility(z2dVar.y ? 0 : 4);
                break;
            case 9:
                ((p7d) obj).f0 = null;
                break;
            case 10:
                ((q8d) ((pv) obj).b).c.setVisibility(4);
                break;
            default:
                ((wcd) obj).L = null;
                break;
        }
    }
}
