// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                if (view instanceof b6c) {
                    b6c b6cVar = (b6c) view;
                    if (!b6cVar.a) {
                        b6cVar.a = true;
                        b6cVar.invalidate();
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
                xwa.J(0);
                ((u5c) view).c.c(uo6.M0(2131743850, null), true, true);
                break;
            case 8:
                xwa.J(1);
                ((u5c) view).c.c(uo6.M0(2131743849, null), true, true);
                break;
            default:
                xwa.J(2);
                ((u5c) view).c.c(uo6.M0(2131743848, null), true, true);
                break;
        }
    }
}
