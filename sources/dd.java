// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ dd(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof iub) {
                    iub iubVar = (iub) view;
                    if (!iubVar.a) {
                        iubVar.a = true;
                        iubVar.invalidate();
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
                pl.v1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                tla.H(0);
                ((bub) view).c.c(ag6.M0(2131743995, null), true, true);
                break;
            case 9:
                tla.H(1);
                ((bub) view).c.c(ag6.M0(2131743994, null), true, true);
                break;
            default:
                tla.H(2);
                ((bub) view).c.c(ag6.M0(2131743993, null), true, true);
                break;
        }
    }
}
