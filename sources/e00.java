// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e00 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o00 b;

    public /* synthetic */ e00(o00 o00Var, byte b) {
        this.a = b;
        this.b = o00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o00 o00Var = this.b;
        switch (b) {
            case 0:
                o00Var.b.invalidate();
                j42 j42Var = o00Var.d;
                if (j42Var != null) {
                    j42Var.invalidate();
                    break;
                }
                break;
            case 1:
                o00Var.q();
                break;
            case 2:
                o00Var.X = false;
                if (!o00Var.Q) {
                    o00Var.q();
                    break;
                }
                break;
            case 3:
                if (!o00Var.Q) {
                    if (o00Var.e0 >= 0 && o00Var.W.g > 0) {
                        o00Var.t();
                        break;
                    } else {
                        o00Var.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = o00.t0;
                l00 l00Var = o00Var.b;
                if (o00Var.e0 >= 0 && l00Var.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) l00Var.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(l00Var.getWindowToken(), 0, new j00(o00Var, o00Var.f0)) && !o00Var.g0) {
                            e00 e00Var = o00Var.h0;
                            cn.r(e00Var);
                            cn.h3(e00Var, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        tk4.g(e, true);
                    }
                }
                break;
        }
    }
}
