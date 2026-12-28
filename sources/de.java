// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                if (view instanceof yhe) {
                    yhe yheVar = (yhe) view;
                    if (!yheVar.a) {
                        yheVar.a = true;
                        yheVar.invalidate();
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
                fna.J(0);
                ((rhe) view).c.c(ki6.M0(2131743850, null), true, true);
                break;
            case 8:
                fna.J(1);
                ((rhe) view).c.c(ki6.M0(2131743849, null), true, true);
                break;
            default:
                fna.J(2);
                ((rhe) view).c.c(ki6.M0(2131743848, null), true, true);
                break;
        }
    }
}
