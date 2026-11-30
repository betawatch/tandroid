// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bu3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ bu3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                cu3 cu3Var = (cu3) callback;
                cu3Var.n = z;
                if (cu3Var.h) {
                    cu3Var.c();
                    break;
                }
                break;
            case 1:
                nu3 nu3Var = (nu3) callback;
                nu3Var.s = z;
                if (nu3Var.n) {
                    nu3Var.c();
                }
                nu3Var.a(z);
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
                    j5a j5aVar = (j5a) callback;
                    j5aVar.d2 = true;
                    e76 e76Var = (e76) j5aVar.n1.getLayoutManager();
                    g76 g76Var = new g76(j5aVar.getContext(), 2);
                    g76Var.a = 1;
                    g76Var.p = (a.getCurrentActionBarHeight() + hl.m) - hl.M(1.0f);
                    e76Var.v0(g76Var);
                    break;
                }
                break;
        }
    }
}
