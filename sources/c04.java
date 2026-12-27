// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class c04 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ c04(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                d04 d04Var = (d04) callback;
                d04Var.n = z;
                if (d04Var.h) {
                    d04Var.c();
                    break;
                }
                break;
            case 1:
                p04 p04Var = (p04) callback;
                p04Var.s = z;
                if (p04Var.n) {
                    p04Var.c();
                }
                p04Var.a(z);
                break;
            case 2:
                SearchView searchView = (SearchView) callback;
                View.OnFocusChangeListener onFocusChangeListener = searchView.h0;
                if (onFocusChangeListener != null) {
                    onFocusChangeListener.onFocusChange(searchView, z);
                    break;
                }
                break;
            default:
                if (z) {
                    uia uiaVar = (uia) callback;
                    uiaVar.c2 = true;
                    vh6 vh6Var = (vh6) uiaVar.m1.getLayoutManager();
                    xh6 xh6Var = new xh6(uiaVar.getContext(), 2);
                    xh6Var.a = 1;
                    xh6Var.p = (a.getCurrentActionBarHeight() + an.m) - an.M(1.0f);
                    vh6Var.v0(xh6Var);
                    break;
                }
                break;
        }
    }
}
