// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d04 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ d04(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                e04 e04Var = (e04) callback;
                e04Var.n = z;
                if (e04Var.h) {
                    e04Var.c();
                    break;
                }
                break;
            case 1:
                q04 q04Var = (q04) callback;
                q04Var.s = z;
                if (q04Var.n) {
                    q04Var.c();
                }
                q04Var.a(z);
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
                    vja vjaVar = (vja) callback;
                    vjaVar.c2 = true;
                    xh6 xh6Var = (xh6) vjaVar.m1.getLayoutManager();
                    zh6 zh6Var = new zh6(vjaVar.getContext(), 2);
                    zh6Var.a = 1;
                    zh6Var.p = (a.getCurrentActionBarHeight() + an.m) - an.M(1.0f);
                    xh6Var.v0(zh6Var);
                    break;
                }
                break;
        }
    }
}
