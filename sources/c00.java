// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m00 b;

    public /* synthetic */ c00(m00 m00Var, byte b) {
        this.a = b;
        this.b = m00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        m00 m00Var = this.b;
        switch (b) {
            case 0:
                m00Var.b.invalidate();
                b42 b42Var = m00Var.d;
                if (b42Var != null) {
                    b42Var.invalidate();
                    break;
                }
                break;
            case 1:
                m00Var.q();
                break;
            case 2:
                m00Var.X = false;
                if (!m00Var.Q) {
                    m00Var.q();
                    break;
                }
                break;
            case 3:
                if (!m00Var.Q) {
                    if (m00Var.e0 >= 0 && m00Var.W.g > 0) {
                        m00Var.t();
                        break;
                    } else {
                        m00Var.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = m00.t0;
                j00 j00Var = m00Var.b;
                if (m00Var.e0 >= 0 && j00Var.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) j00Var.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(j00Var.getWindowToken(), 0, new h00(m00Var, m00Var.f0)) && !m00Var.g0) {
                            c00 c00Var = m00Var.h0;
                            an.r(c00Var);
                            an.i3(c00Var, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        lk4.g(e, true);
                    }
                }
                break;
        }
    }
}
