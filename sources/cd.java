// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ cd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof usb) {
                    usb usbVar = (usb) view;
                    if (!usbVar.a) {
                        usbVar.a = true;
                        usbVar.invalidate();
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
                ol.u1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                lka.H(0);
                ((nsb) view).c.c(of6.M0(2131744040, null), true, true);
                break;
            case 9:
                lka.H(1);
                ((nsb) view).c.c(of6.M0(2131744039, null), true, true);
                break;
            default:
                lka.H(2);
                ((nsb) view).c.c(of6.M0(2131744038, null), true, true);
                break;
        }
    }
}
