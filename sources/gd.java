// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
                if (view instanceof mzb) {
                    mzb mzbVar = (mzb) view;
                    if (!mzbVar.a) {
                        mzbVar.a = true;
                        mzbVar.invalidate();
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
                hqa.J(0);
                ((fzb) view).c.c(wi6.M0(2131743878, null), true, true);
                break;
            case 8:
                hqa.J(1);
                ((fzb) view).c.c(wi6.M0(2131743877, null), true, true);
                break;
            default:
                hqa.J(2);
                ((fzb) view).c.c(wi6.M0(2131743876, null), true, true);
                break;
        }
    }
}
