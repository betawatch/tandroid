// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pv3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ pv3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                qv3 qv3Var = (qv3) callback;
                qv3Var.n = z;
                if (qv3Var.h) {
                    qv3Var.c();
                    break;
                }
                break;
            case 1:
                bw3 bw3Var = (bw3) callback;
                bw3Var.s = z;
                if (bw3Var.n) {
                    bw3Var.c();
                }
                bw3Var.a(z);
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
                    b7a b7aVar = (b7a) callback;
                    b7aVar.Z1 = true;
                    u86 u86Var = (u86) b7aVar.j1.getLayoutManager();
                    w86 w86Var = new w86(b7aVar.getContext(), 2);
                    w86Var.a = 1;
                    w86Var.p = (a.getCurrentActionBarHeight() + ol.m) - ol.M(1.0f);
                    u86Var.v0(w86Var);
                    break;
                }
                break;
        }
    }
}
