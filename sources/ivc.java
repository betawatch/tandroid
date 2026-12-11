// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ivc extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ivc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((nvc) obj).e.setVisibility(8);
                break;
            case 1:
                ((kxc) obj).f();
                break;
            case 2:
                hzc hzcVar = (hzc) obj;
                if (hzcVar.S0 == animator) {
                    hzcVar.S0 = null;
                    break;
                }
                break;
            case 3:
                fzc fzcVar = (fzc) obj;
                fzcVar.n = false;
                fzcVar.r = null;
                fzcVar.c.setLayerType(0, null);
                break;
            case 4:
                nzc nzcVar = (nzc) obj;
                nzcVar.O = 0.0f;
                nzcVar.P = 0.0f;
                nzcVar.c0 = null;
                break;
            case 5:
                m0d m0dVar = (m0d) obj;
                m0dVar.J = null;
                m0dVar.j0 = 1.0f;
                m0dVar.i0 = 0.0f;
                m0dVar.h0 = 0.0f;
                m0dVar.b();
                break;
            case 6:
                y1d y1dVar = (y1d) obj;
                EditTextBoldCursor editTextBoldCursor = y1dVar.b;
                if (y1dVar.s == animator) {
                    y1dVar.s = null;
                    y1dVar.a.setVisibility(y1dVar.E ? 4 : 0);
                    editTextBoldCursor.setVisibility(y1dVar.E ? 0 : 4);
                    if (y1dVar.E && !y1dVar.F) {
                        editTextBoldCursor.requestFocus();
                        am.H3(editTextBoldCursor);
                        break;
                    }
                }
                break;
            case 7:
                o2d o2dVar = (o2d) obj;
                o2dVar.n = null;
                o2dVar.d.setVisibility(o2dVar.x ? 4 : 0);
                o2dVar.f.setVisibility(o2dVar.y ? 0 : 4);
                break;
            case 8:
                ((g7d) obj).f0 = null;
                break;
            case 9:
                ((h8d) ((ov) obj).b).c.setVisibility(4);
                break;
            default:
                ((ocd) obj).L = null;
                break;
        }
    }
}
