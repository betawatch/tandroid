// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class de implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ de(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof wke) {
                    wke wkeVar = (wke) view;
                    if (!wkeVar.a) {
                        wkeVar.a = true;
                        wkeVar.invalidate();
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
                apa.J(0);
                ((nke) view).c.c(fj6.M0(2131743816, null), true, true);
                break;
            case 8:
                apa.J(1);
                ((nke) view).c.c(fj6.M0(2131743815, null), true, true);
                break;
            default:
                apa.J(2);
                ((nke) view).c.c(fj6.M0(2131743814, null), true, true);
                break;
        }
    }
}
