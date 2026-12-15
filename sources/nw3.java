// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nw3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ nw3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                ow3 ow3Var = (ow3) callback;
                ow3Var.n = z;
                if (ow3Var.h) {
                    ow3Var.c();
                    break;
                }
                break;
            case 1:
                zw3 zw3Var = (zw3) callback;
                zw3Var.s = z;
                if (zw3Var.n) {
                    zw3Var.c();
                }
                zw3Var.a(z);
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
                    qaa qaaVar = (qaa) callback;
                    qaaVar.Z1 = true;
                    nb6 nb6Var = (nb6) qaaVar.j1.getLayoutManager();
                    pb6 pb6Var = new pb6(qaaVar.getContext(), 2);
                    pb6Var.a = 1;
                    pb6Var.p = (a.getCurrentActionBarHeight() + bm.m) - bm.M(1.0f);
                    nb6Var.v0(pb6Var);
                    break;
                }
                break;
        }
    }
}
