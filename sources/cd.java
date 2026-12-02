// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                if (view instanceof vsb) {
                    vsb vsbVar = (vsb) view;
                    if (!vsbVar.a) {
                        vsbVar.a = true;
                        vsbVar.invalidate();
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
                mka.H(0);
                ((osb) view).c.c(pf6.M0(2131744040, null), true, true);
                break;
            case 9:
                mka.H(1);
                ((osb) view).c.c(pf6.M0(2131744039, null), true, true);
                break;
            default:
                mka.H(2);
                ((osb) view).c.c(pf6.M0(2131744038, null), true, true);
                break;
        }
    }
}
