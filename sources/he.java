// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
                if (view instanceof i7c) {
                    i7c i7cVar = (i7c) view;
                    if (!i7cVar.a) {
                        i7cVar.a = true;
                        i7cVar.invalidate();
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
                yxa.J(0);
                ((b7c) view).c.c(xo6.M0(2131743847, null), true, true);
                break;
            case 8:
                yxa.J(1);
                ((b7c) view).c.c(xo6.M0(2131743846, null), true, true);
                break;
            default:
                yxa.J(2);
                ((b7c) view).c.c(xo6.M0(2131743845, null), true, true);
                break;
        }
    }
}
