// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                if (view instanceof uwb) {
                    uwb uwbVar = (uwb) view;
                    if (!uwbVar.a) {
                        uwbVar.a = true;
                        uwbVar.invalidate();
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
                doa.H(0);
                ((nwb) view).c.c(fi6.M0(2131743957, null), true, true);
                break;
            case 8:
                doa.H(1);
                ((nwb) view).c.c(fi6.M0(2131743956, null), true, true);
                break;
            default:
                doa.H(2);
                ((nwb) view).c.c(fi6.M0(2131743955, null), true, true);
                break;
        }
    }
}
