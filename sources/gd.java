// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                if (view instanceof fxb) {
                    fxb fxbVar = (fxb) view;
                    if (!fxbVar.a) {
                        fxbVar.a = true;
                        fxbVar.invalidate();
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
                joa.H(0);
                ((ywb) view).c.c(ki6.M0(2131743957, null), true, true);
                break;
            case 8:
                joa.H(1);
                ((ywb) view).c.c(ki6.M0(2131743956, null), true, true);
                break;
            default:
                joa.H(2);
                ((ywb) view).c.c(ki6.M0(2131743955, null), true, true);
                break;
        }
    }
}
