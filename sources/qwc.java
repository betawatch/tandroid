// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class qwc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qwc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((twc) obj).f();
                break;
            case 1:
                pyc pycVar = (pyc) obj;
                if (pycVar.S0 == animator) {
                    pycVar.S0 = null;
                    break;
                }
                break;
            case 2:
                nyc nycVar = (nyc) obj;
                nycVar.n = false;
                nycVar.r = null;
                nycVar.c.setLayerType(0, null);
                break;
            case 3:
                wyc wycVar = (wyc) obj;
                wycVar.O = 0.0f;
                wycVar.P = 0.0f;
                wycVar.c0 = null;
                break;
            case 4:
                vzc vzcVar = (vzc) obj;
                vzcVar.J = null;
                vzcVar.j0 = 1.0f;
                vzcVar.i0 = 0.0f;
                vzcVar.h0 = 0.0f;
                vzcVar.b();
                break;
            case 5:
                h1d h1dVar = (h1d) obj;
                EditTextBoldCursor editTextBoldCursor = h1dVar.b;
                if (h1dVar.s == animator) {
                    h1dVar.s = null;
                    h1dVar.a.setVisibility(h1dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(h1dVar.E ? 0 : 4);
                    if (h1dVar.E && !h1dVar.F) {
                        editTextBoldCursor.requestFocus();
                        pl.G3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 6:
                w1d w1dVar = (w1d) obj;
                w1dVar.n = null;
                w1dVar.d.setVisibility(w1dVar.x ? 4 : 0);
                w1dVar.f.setVisibility(w1dVar.y ? 0 : 4);
                break;
            case 7:
                ((o6d) obj).f0 = null;
                break;
            case 8:
                ((p7d) ((fv) obj).b).c.setVisibility(4);
                break;
            default:
                ((xbd) obj).L = null;
                break;
        }
    }
}
