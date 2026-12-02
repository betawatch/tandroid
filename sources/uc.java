// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ uc(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof csb) {
                    csb csbVar = (csb) view;
                    if (!csbVar.a) {
                        csbVar.a = true;
                        csbVar.invalidate();
                        break;
                    }
                }
                break;
            case 1:
                view.setBackgroundDrawable(null);
                break;
            case 2:
            case 4:
                view.callOnClick();
                break;
            case 3:
                view.performClick();
                break;
            case 5:
                gl.u1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                wja.H(0);
                ((vrb) view).c.c(ue6.M0(2131744041, null), true, true);
                break;
            case 9:
                wja.H(1);
                ((vrb) view).c.c(ue6.M0(2131744040, null), true, true);
                break;
            default:
                wja.H(2);
                ((vrb) view).c.c(ue6.M0(2131744039, null), true, true);
                break;
        }
    }
}
