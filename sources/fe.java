// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class fe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ View b;

    public /* synthetic */ fe(View view, byte b) {
        this.a = b;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        View view = this.b;
        switch (b) {
            case 0:
                if (view instanceof yte) {
                    yte yteVar = (yte) view;
                    if (!yteVar.a) {
                        yteVar.a = true;
                        yteVar.invalidate();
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
                oia.J(0);
                ((pte) view).c.c(rf6.M0(2131743814, null), true, true);
                break;
            case 8:
                oia.J(1);
                ((pte) view).c.c(rf6.M0(2131743813, null), true, true);
                break;
            default:
                oia.J(2);
                ((pte) view).c.c(rf6.M0(2131743812, null), true, true);
                break;
        }
    }
}
