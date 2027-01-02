// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                if (view instanceof cue) {
                    cue cueVar = (cue) view;
                    if (!cueVar.a) {
                        cueVar.a = true;
                        cueVar.invalidate();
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
                yda.J(0);
                ((tte) view).c.c(md6.M0(2131743752, null), true, true);
                break;
            case 8:
                yda.J(1);
                ((tte) view).c.c(md6.M0(2131743751, null), true, true);
                break;
            default:
                yda.J(2);
                ((tte) view).c.c(md6.M0(2131743750, null), true, true);
                break;
        }
    }
}
