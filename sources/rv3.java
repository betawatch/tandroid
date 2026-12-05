// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rv3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ rv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                sv3 sv3Var = (sv3) callback;
                sv3Var.n = z;
                if (sv3Var.h) {
                    sv3Var.c();
                    break;
                }
                break;
            case 1:
                dw3 dw3Var = (dw3) callback;
                dw3Var.s = z;
                if (dw3Var.n) {
                    dw3Var.c();
                }
                dw3Var.a(z);
                break;
            case 2:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.e0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    break;
                }
                break;
            default:
                if (z) {
                    k8a k8aVar = (k8a) callback;
                    k8aVar.Z1 = true;
                    g96 g96Var = (g96) k8aVar.j1.getLayoutManager();
                    i96 i96Var = new i96(k8aVar.getContext(), 2);
                    i96Var.a = 1;
                    i96Var.p = (a.getCurrentActionBarHeight() + pl.m) - pl.M(1.0f);
                    g96Var.v0(i96Var);
                    break;
                }
                break;
        }
    }
}
