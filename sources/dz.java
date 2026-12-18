// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mz b;

    public /* synthetic */ dz(mz mzVar, byte b) {
        this.a = b;
        this.b = mzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mz mzVar = this.b;
        switch (b) {
            case 0:
                mzVar.b.invalidate();
                m32 m32Var = mzVar.d;
                if (m32Var != null) {
                    m32Var.invalidate();
                    break;
                }
                break;
            case 1:
                mzVar.q();
                break;
            case 2:
                mzVar.X = false;
                if (!mzVar.Q) {
                    mzVar.q();
                    break;
                }
                break;
            case 3:
                if (!mzVar.Q) {
                    if (mzVar.e0 >= 0 && mzVar.W.g > 0) {
                        mzVar.t();
                        break;
                    } else {
                        mzVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = mz.t0;
                jz jzVar = mzVar.b;
                if (mzVar.e0 >= 0 && jzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) jzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(jzVar.getWindowToken(), 0, new hz(mzVar, mzVar.f0)) && !mzVar.g0) {
                            dz dzVar = mzVar.h0;
                            cm.r(dzVar);
                            cm.g3(dzVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                break;
        }
    }
}
