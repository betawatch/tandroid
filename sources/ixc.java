// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class ixc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ixc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                jxc jxcVar = (jxc) obj;
                jxcVar.J = null;
                jxcVar.j0 = 1.0f;
                jxcVar.i0 = 0.0f;
                jxcVar.h0 = 0.0f;
                jxcVar.b();
                break;
            case 1:
                yyc yycVar = (yyc) obj;
                EditTextBoldCursor editTextBoldCursor = yycVar.b;
                if (yycVar.s == animator) {
                    yycVar.s = null;
                    yycVar.a.setVisibility(yycVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(yycVar.E ? 0 : 4);
                    if (yycVar.E && !yycVar.F) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 2:
                ozc ozcVar = (ozc) obj;
                ozcVar.n = null;
                ozcVar.d.setVisibility(ozcVar.x ? 4 : 0);
                ozcVar.f.setVisibility(ozcVar.y ? 0 : 4);
                break;
            case 3:
                ((a4d) obj).f0 = null;
                break;
            case 4:
                ((c5d) ((ru) obj).b).c.setVisibility(4);
                break;
            default:
                ((k9d) obj).L = null;
                break;
        }
    }
}
