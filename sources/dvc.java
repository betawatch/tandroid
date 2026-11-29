// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class dvc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dvc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                evc evcVar = (evc) obj;
                evcVar.J = null;
                evcVar.j0 = 1.0f;
                evcVar.i0 = 0.0f;
                evcVar.h0 = 0.0f;
                evcVar.b();
                break;
            case 1:
                twc twcVar = (twc) obj;
                EditTextBoldCursor editTextBoldCursor = twcVar.b;
                if (twcVar.s == animator) {
                    twcVar.s = null;
                    twcVar.a.setVisibility(twcVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(twcVar.E ? 0 : 4);
                    if (twcVar.E && !twcVar.F) {
                        editTextBoldCursor.requestFocus();
                        hm.E3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 2:
                ixc ixcVar = (ixc) obj;
                ixcVar.n = null;
                ixcVar.d.setVisibility(ixcVar.x ? 4 : 0);
                ixcVar.f.setVisibility(ixcVar.y ? 0 : 4);
                break;
            case 3:
                ((p1d) obj).f0 = null;
                break;
            case 4:
                ((q2d) ((sv) obj).b).c.setVisibility(4);
                break;
            default:
                ((a7d) obj).L = null;
                break;
        }
    }
}
