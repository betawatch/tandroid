// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class hxc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hxc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ixc ixcVar = (ixc) obj;
                ixcVar.J = null;
                ixcVar.j0 = 1.0f;
                ixcVar.i0 = 0.0f;
                ixcVar.h0 = 0.0f;
                ixcVar.b();
                break;
            case 1:
                wyc wycVar = (wyc) obj;
                EditTextBoldCursor editTextBoldCursor = wycVar.b;
                if (wycVar.s == animator) {
                    wycVar.s = null;
                    wycVar.a.setVisibility(wycVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(wycVar.E ? 0 : 4);
                    if (wycVar.E && !wycVar.F) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 2:
                mzc mzcVar = (mzc) obj;
                mzcVar.n = null;
                mzcVar.d.setVisibility(mzcVar.x ? 4 : 0);
                mzcVar.f.setVisibility(mzcVar.y ? 0 : 4);
                break;
            case 3:
                ((z3d) obj).f0 = null;
                break;
            case 4:
                ((a5d) ((ru) obj).b).c.setVisibility(4);
                break;
            default:
                ((j9d) obj).L = null;
                break;
        }
    }
}
