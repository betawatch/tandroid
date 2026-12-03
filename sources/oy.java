// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oy implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xy b;

    public /* synthetic */ oy(xy xyVar, byte b) {
        this.a = b;
        this.b = xyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xy xyVar = this.b;
        switch (b) {
            case 0:
                xyVar.b.invalidate();
                g22 g22Var = xyVar.d;
                if (g22Var != null) {
                    g22Var.invalidate();
                    break;
                }
                break;
            case 1:
                xyVar.q();
                break;
            case 2:
                xyVar.U = false;
                if (!xyVar.N) {
                    xyVar.q();
                    break;
                }
                break;
            case 3:
                if (!xyVar.N) {
                    if (xyVar.b0 >= 0 && xyVar.T.g > 0) {
                        xyVar.t();
                        break;
                    } else {
                        xyVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = xy.q0;
                uy uyVar = xyVar.b;
                if (xyVar.b0 >= 0 && uyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) uyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(uyVar.getWindowToken(), 0, new sy(xyVar, xyVar.c0)) && !xyVar.d0) {
                            oy oyVar = xyVar.e0;
                            pl.r(oyVar);
                            pl.f3(oyVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        ve4.g(e, true);
                    }
                }
                break;
        }
    }
}
