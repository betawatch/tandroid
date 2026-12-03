// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    c7a c7aVar = (c7a) callback;
                    c7aVar.Z1 = true;
                    v86 v86Var = (v86) c7aVar.j1.getLayoutManager();
                    x86 x86Var = new x86(c7aVar.getContext(), 2);
                    x86Var.a = 1;
                    x86Var.p = (a.getCurrentActionBarHeight() + ol.m) - ol.M(1.0f);
                    v86Var.v0(x86Var);
                    break;
                }
                break;
        }
    }
}
