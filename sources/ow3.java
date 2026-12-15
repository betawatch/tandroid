// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ow3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ ow3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                pw3 pw3Var = (pw3) callback;
                pw3Var.n = z;
                if (pw3Var.h) {
                    pw3Var.c();
                    break;
                }
                break;
            case 1:
                ax3 ax3Var = (ax3) callback;
                ax3Var.s = z;
                if (ax3Var.n) {
                    ax3Var.c();
                }
                ax3Var.a(z);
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
                    taa taaVar = (taa) callback;
                    taaVar.Z1 = true;
                    qb6 qb6Var = (qb6) taaVar.j1.getLayoutManager();
                    sb6 sb6Var = new sb6(taaVar.getContext(), 2);
                    sb6Var.a = 1;
                    sb6Var.p = (a.getCurrentActionBarHeight() + bm.m) - bm.M(1.0f);
                    qb6Var.v0(sb6Var);
                    break;
                }
                break;
        }
    }
}
