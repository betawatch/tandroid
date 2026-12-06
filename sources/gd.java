// default package

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                if (view instanceof pub) {
                    pub pubVar = (pub) view;
                    if (!pubVar.a) {
                        pubVar.a = true;
                        pubVar.invalidate();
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
                ul.v1(view);
                break;
            case 6:
                view.invalidate();
                break;
            case 7:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
            case 8:
                fma.H(0);
                ((iub) view).c.c(fg6.M0(2131743996, null), true, true);
                break;
            case 9:
                fma.H(1);
                ((iub) view).c.c(fg6.M0(2131743995, null), true, true);
                break;
            default:
                fma.H(2);
                ((iub) view).c.c(fg6.M0(2131743994, null), true, true);
                break;
        }
    }
}
