// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
                if (view instanceof dxb) {
                    dxb dxbVar = (dxb) view;
                    if (!dxbVar.a) {
                        dxbVar.a = true;
                        dxbVar.invalidate();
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
                hoa.H(0);
                ((wwb) view).c.c(ii6.M0(2131743957, null), true, true);
                break;
            case 8:
                hoa.H(1);
                ((wwb) view).c.c(ii6.M0(2131743956, null), true, true);
                break;
            default:
                hoa.H(2);
                ((wwb) view).c.c(ii6.M0(2131743955, null), true, true);
                break;
        }
    }
}
