// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ gd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof bxb) {
                    bxb bxbVar = (bxb) view;
                    if (!bxbVar.a) {
                        bxbVar.a = true;
                        bxbVar.invalidate();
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
                view.invalidate();
                break;
            case 6:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 7:
                goa.H(0);
                ((uwb) view).c.c(hi6.M0(2131743957, null), true, true);
                break;
            case 8:
                goa.H(1);
                ((uwb) view).c.c(hi6.M0(2131743956, null), true, true);
                break;
            default:
                goa.H(2);
                ((uwb) view).c.c(hi6.M0(2131743955, null), true, true);
                break;
        }
    }
}
