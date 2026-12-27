// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class he implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ he(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof dpd) {
                    dpd dpdVar = (dpd) view;
                    if (!dpdVar.a) {
                        dpdVar.a = true;
                        dpdVar.invalidate();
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
                pwa.J(0);
                ((wod) view).c.c(oo6.M0(2131743850, null), true, true);
                break;
            case 8:
                pwa.J(1);
                ((wod) view).c.c(oo6.M0(2131743849, null), true, true);
                break;
            default:
                pwa.J(2);
                ((wod) view).c.c(oo6.M0(2131743848, null), true, true);
                break;
        }
    }
}
