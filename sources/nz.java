// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class nz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xz b;

    public /* synthetic */ nz(xz xzVar, byte b) {
        this.a = b;
        this.b = xzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xz xzVar = this.b;
        switch (b) {
            case 0:
                xzVar.b.invalidate();
                g22 g22Var = xzVar.d;
                if (g22Var != null) {
                    g22Var.invalidate();
                    break;
                }
                break;
            case 1:
                xzVar.q();
                break;
            case 2:
                xzVar.X = false;
                if (!xzVar.Q) {
                    xzVar.q();
                    break;
                }
                break;
            case 3:
                if (!xzVar.Q) {
                    if (xzVar.e0 >= 0 && xzVar.W.g > 0) {
                        xzVar.t();
                        break;
                    } else {
                        xzVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = xz.t0;
                uz uzVar = xzVar.b;
                if (xzVar.e0 >= 0 && uzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) uzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(uzVar.getWindowToken(), 0, new sz(xzVar, xzVar.f0)) && !xzVar.g0) {
                            nz nzVar = xzVar.h0;
                            nm.r(nzVar);
                            nm.i3(nzVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        ug4.g(e, true);
                    }
                }
                break;
        }
    }
}
