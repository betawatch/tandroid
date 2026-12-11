// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ fd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof hvb) {
                    hvb hvbVar = (hvb) view;
                    if (!hvbVar.a) {
                        hvbVar.a = true;
                        hvbVar.invalidate();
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
                uma.H(0);
                ((avb) view).c.c(jh6.M0(2131743973, null), true, true);
                break;
            case 8:
                uma.H(1);
                ((avb) view).c.c(jh6.M0(2131743972, null), true, true);
                break;
            default:
                uma.H(2);
                ((avb) view).c.c(jh6.M0(2131743971, null), true, true);
                break;
        }
    }
}
