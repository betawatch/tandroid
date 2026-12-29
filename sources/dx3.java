// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class dx3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ dx3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ex3 ex3Var = (ex3) callback;
                ex3Var.n = z;
                if (ex3Var.h) {
                    ex3Var.c();
                    break;
                }
                break;
            case 1:
                qx3 qx3Var = (qx3) callback;
                qx3Var.s = z;
                if (qx3Var.n) {
                    qx3Var.c();
                }
                qx3Var.a(z);
                break;
            case 2:
                u54 u54Var = (u54) callback;
                if (z) {
                    u54Var.a1 = nm.H0();
                    zz6.e0(u54Var.g1).P(u54Var.a1, false);
                    break;
                }
                break;
            case 3:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.h0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    break;
                }
                break;
            default:
                if (z) {
                    uba ubaVar = (uba) callback;
                    ubaVar.c2 = true;
                    xb6 xb6Var = (xb6) ubaVar.m1.getLayoutManager();
                    zb6 zb6Var = new zb6(ubaVar.getContext(), 2);
                    zb6Var.a = 1;
                    zb6Var.p = (a.getCurrentActionBarHeight() + nm.m) - nm.M(1.0f);
                    xb6Var.v0(zb6Var);
                    break;
                }
                break;
        }
    }
}
