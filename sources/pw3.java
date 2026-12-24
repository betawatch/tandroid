// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class pw3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ pw3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                qw3 qw3Var = (qw3) callback;
                qw3Var.n = z;
                if (qw3Var.h) {
                    qw3Var.c();
                    break;
                }
                break;
            case 1:
                bx3 bx3Var = (bx3) callback;
                bx3Var.s = z;
                if (bx3Var.n) {
                    bx3Var.c();
                }
                bx3Var.a(z);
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
                    oca ocaVar = (oca) callback;
                    ocaVar.Z1 = true;
                    cc6 cc6Var = (cc6) ocaVar.j1.getLayoutManager();
                    ec6 ec6Var = new ec6(ocaVar.getContext(), 2);
                    ec6Var.a = 1;
                    ec6Var.p = (a.getCurrentActionBarHeight() + bm.m) - bm.M(1.0f);
                    cc6Var.v0(ec6Var);
                    break;
                }
                break;
        }
    }
}
