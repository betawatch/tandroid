// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class eyc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eyc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                fyc fycVar = (fyc) obj;
                fycVar.J = null;
                fycVar.j0 = 1.0f;
                fycVar.i0 = 0.0f;
                fycVar.h0 = 0.0f;
                fycVar.b();
                break;
            case 1:
                tzc tzcVar = (tzc) obj;
                EditTextBoldCursor editTextBoldCursor = tzcVar.b;
                if (tzcVar.s == animator) {
                    tzcVar.s = null;
                    tzcVar.a.setVisibility(tzcVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(tzcVar.E ? 0 : 4);
                    if (tzcVar.E && !tzcVar.F) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 2:
                j0d j0dVar = (j0d) obj;
                j0dVar.n = null;
                j0dVar.d.setVisibility(j0dVar.x ? 4 : 0);
                j0dVar.f.setVisibility(j0dVar.y ? 0 : 4);
                break;
            case 3:
                ((z4d) obj).f0 = null;
                break;
            case 4:
                ((a6d) ((ev) obj).b).c.setVisibility(4);
                break;
            default:
                ((jad) obj).L = null;
                break;
        }
    }
}
