// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy b;

    public /* synthetic */ ny(wy wyVar, byte b) {
        this.a = b;
        this.b = wyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wy wyVar = this.b;
        switch (b) {
            case 0:
                wyVar.b.invalidate();
                f22 f22Var = wyVar.d;
                if (f22Var != null) {
                    f22Var.invalidate();
                    break;
                }
                break;
            case 1:
                wyVar.q();
                break;
            case 2:
                wyVar.U = false;
                if (!wyVar.N) {
                    wyVar.q();
                    break;
                }
                break;
            case 3:
                if (!wyVar.N) {
                    if (wyVar.b0 >= 0 && wyVar.T.g > 0) {
                        wyVar.t();
                        break;
                    } else {
                        wyVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = wy.q0;
                ty tyVar = wyVar.b;
                if (wyVar.b0 >= 0 && tyVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) tyVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(tyVar.getWindowToken(), 0, new ry(wyVar, wyVar.c0)) && !wyVar.d0) {
                            ny nyVar = wyVar.e0;
                            ol.r(nyVar);
                            ol.e3(nyVar, 2500L);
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
