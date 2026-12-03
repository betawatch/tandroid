// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class dyc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dyc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                eyc eycVar = (eyc) obj;
                eycVar.J = null;
                eycVar.j0 = 1.0f;
                eycVar.i0 = 0.0f;
                eycVar.h0 = 0.0f;
                eycVar.b();
                break;
            case 1:
                szc szcVar = (szc) obj;
                EditTextBoldCursor editTextBoldCursor = szcVar.b;
                if (szcVar.s == animator) {
                    szcVar.s = null;
                    szcVar.a.setVisibility(szcVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(szcVar.E ? 0 : 4);
                    if (szcVar.E && !szcVar.F) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 2:
                i0d i0dVar = (i0d) obj;
                i0dVar.n = null;
                i0dVar.d.setVisibility(i0dVar.x ? 4 : 0);
                i0dVar.f.setVisibility(i0dVar.y ? 0 : 4);
                break;
            case 3:
                ((y4d) obj).f0 = null;
                break;
            case 4:
                ((z5d) ((ev) obj).b).c.setVisibility(4);
                break;
            default:
                ((iad) obj).L = null;
                break;
        }
    }
}
