// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                pl.v1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                mka.H(0);
                ((osb) view).c.c(qf6.M0(2131744038, null), true, true);
                break;
            case 9:
                mka.H(1);
                ((osb) view).c.c(qf6.M0(2131744037, null), true, true);
                break;
            default:
                mka.H(2);
                ((osb) view).c.c(qf6.M0(2131744036, null), true, true);
                break;
        }
    }
}
