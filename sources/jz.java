// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tz b;

    public /* synthetic */ jz(tz tzVar, byte b) {
        this.a = b;
        this.b = tzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tz tzVar = this.b;
        switch (b) {
            case 0:
                tzVar.b.invalidate();
                c12 c12Var = tzVar.d;
                if (c12Var != null) {
                    c12Var.invalidate();
                    break;
                }
                break;
            case 1:
                tzVar.q();
                break;
            case 2:
                tzVar.X = false;
                if (!tzVar.Q) {
                    tzVar.q();
                    break;
                }
                break;
            case 3:
                if (!tzVar.Q) {
                    if (tzVar.e0 >= 0 && tzVar.W.g > 0) {
                        tzVar.t();
                        break;
                    } else {
                        tzVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = tz.t0;
                qz qzVar = tzVar.b;
                if (tzVar.e0 >= 0 && qzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) qzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(qzVar.getWindowToken(), 0, new oz(tzVar, tzVar.f0)) && !tzVar.g0) {
                            jz jzVar = tzVar.h0;
                            pm.r(jzVar);
                            pm.i3(jzVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        qe4.g(e, true);
                    }
                }
                break;
        }
    }
}
