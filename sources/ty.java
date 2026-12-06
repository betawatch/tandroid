// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ty implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cz b;

    public /* synthetic */ ty(cz czVar, byte b) {
        this.a = b;
        this.b = czVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cz czVar = this.b;
        switch (b) {
            case 0:
                czVar.b.invalidate();
                k22 k22Var = czVar.d;
                if (k22Var != null) {
                    k22Var.invalidate();
                    break;
                }
                break;
            case 1:
                czVar.r();
                break;
            case 2:
                czVar.U = false;
                if (!czVar.N) {
                    czVar.r();
                    break;
                }
                break;
            case 3:
                if (!czVar.N) {
                    if (czVar.b0 >= 0 && czVar.T.g > 0) {
                        czVar.u();
                        break;
                    } else {
                        czVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = cz.q0;
                zy zyVar = czVar.b;
                if (czVar.b0 >= 0 && zyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) zyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(zyVar.getWindowToken(), 0, new xy(czVar, czVar.c0)) && !czVar.d0) {
                            ty tyVar = czVar.e0;
                            ul.r(tyVar);
                            ul.f3(tyVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        if4.g(e, true);
                    }
                }
                break;
        }
    }
}
