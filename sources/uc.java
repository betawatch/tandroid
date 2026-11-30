// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                if (view instanceof npb) {
                    npb npbVar = (npb) view;
                    if (!npbVar.a) {
                        npbVar.a = true;
                        npbVar.invalidate();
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
                kha.H(0);
                ((gpb) view).c.c(sc6.M0(2131744046, null), true, true);
                break;
            case 9:
                kha.H(1);
                ((gpb) view).c.c(sc6.M0(2131744045, null), true, true);
                break;
            default:
                kha.H(2);
                ((gpb) view).c.c(sc6.M0(2131744044, null), true, true);
                break;
        }
    }
}
