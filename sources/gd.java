// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
                if (view instanceof g5c) {
                    g5c g5cVar = (g5c) view;
                    if (!g5cVar.a) {
                        g5cVar.a = true;
                        g5cVar.invalidate();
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
                hwa.H(0);
                ((z4c) view).c.c(on6.M0(2131743921, null), true, true);
                break;
            case 8:
                hwa.H(1);
                ((z4c) view).c.c(on6.M0(2131743920, null), true, true);
                break;
            default:
                hwa.H(2);
                ((z4c) view).c.c(on6.M0(2131743919, null), true, true);
                break;
        }
    }
}
