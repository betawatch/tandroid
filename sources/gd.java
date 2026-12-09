// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                if (view instanceof lvb) {
                    lvb lvbVar = (lvb) view;
                    if (!lvbVar.a) {
                        lvbVar.a = true;
                        lvbVar.invalidate();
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
                bna.H(0);
                ((evb) view).c.c(kh6.M0(2131743987, null), true, true);
                break;
            case 8:
                bna.H(1);
                ((evb) view).c.c(kh6.M0(2131743986, null), true, true);
                break;
            default:
                bna.H(2);
                ((evb) view).c.c(kh6.M0(2131743985, null), true, true);
                break;
        }
    }
}
