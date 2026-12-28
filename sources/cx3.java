// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cx3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ cx3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                dx3 dx3Var = (dx3) callback;
                dx3Var.n = z;
                if (dx3Var.h) {
                    dx3Var.c();
                    break;
                }
                break;
            case 1:
                px3 px3Var = (px3) callback;
                px3Var.s = z;
                if (px3Var.n) {
                    px3Var.c();
                }
                px3Var.a(z);
                break;
            case 2:
                t54 t54Var = (t54) callback;
                if (z) {
                    t54Var.a1 = nm.H0();
                    sy6.e0(t54Var.g1).P(t54Var.a1, false);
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
                    z9a z9aVar = (z9a) callback;
                    z9aVar.c2 = true;
                    tb6 tb6Var = (tb6) z9aVar.m1.getLayoutManager();
                    vb6 vb6Var = new vb6(z9aVar.getContext(), 2);
                    vb6Var.a = 1;
                    vb6Var.p = (a.getCurrentActionBarHeight() + nm.m) - nm.M(1.0f);
                    tb6Var.v0(vb6Var);
                    break;
                }
                break;
        }
    }
}
