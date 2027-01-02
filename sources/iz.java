// default package

import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sz b;

    public /* synthetic */ iz(sz szVar, byte b) {
        this.a = b;
        this.b = szVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sz szVar = this.b;
        switch (b) {
            case 0:
                szVar.b.invalidate();
                p02 p02Var = szVar.d;
                if (p02Var != null) {
                    p02Var.invalidate();
                    break;
                }
                break;
            case 1:
                szVar.q();
                break;
            case 2:
                szVar.X = false;
                if (!szVar.Q) {
                    szVar.q();
                    break;
                }
                break;
            case 3:
                if (!szVar.Q) {
                    if (szVar.e0 >= 0 && szVar.W.g > 0) {
                        szVar.t();
                        break;
                    } else {
                        szVar.f();
                        break;
                    }
                }
                break;
            default:
                DecelerateInterpolator decelerateInterpolator = sz.t0;
                pz pzVar = szVar.b;
                if (szVar.e0 >= 0 && pzVar.getWindowToken() != null) {
                    try {
                        InputMethodManager inputMethodManager = (InputMethodManager) pzVar.getContext().getSystemService("input_method");
                        if (inputMethodManager != null && !inputMethodManager.hideSoftInputFromWindow(pzVar.getWindowToken(), 0, new nz(szVar, szVar.f0)) && !szVar.g0) {
                            iz izVar = szVar.h0;
                            pm.r(izVar);
                            pm.i3(izVar, 2500L);
                            break;
                        }
                    } catch (Exception e) {
                        xc4.g(e, true);
                    }
                }
                break;
        }
    }
}
