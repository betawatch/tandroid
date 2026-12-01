// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                if (view instanceof asb) {
                    asb asbVar = (asb) view;
                    if (!asbVar.a) {
                        asbVar.a = true;
                        asbVar.invalidate();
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
                vja.H(0);
                ((trb) view).c.c(ve6.M0(2131744046, null), true, true);
                break;
            case 9:
                vja.H(1);
                ((trb) view).c.c(ve6.M0(2131744045, null), true, true);
                break;
            default:
                vja.H(2);
                ((trb) view).c.c(ve6.M0(2131744044, null), true, true);
                break;
        }
    }
}
