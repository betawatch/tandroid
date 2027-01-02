// default package

import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class du3 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ KeyEvent.Callback b;

    public /* synthetic */ du3(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.b = callback;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        KeyEvent.Callback callback = this.b;
        switch (b) {
            case 0:
                eu3 eu3Var = (eu3) callback;
                eu3Var.n = z;
                if (eu3Var.h) {
                    eu3Var.c();
                    break;
                }
                break;
            case 1:
                qu3 qu3Var = (qu3) callback;
                qu3Var.s = z;
                if (qu3Var.n) {
                    qu3Var.c();
                }
                qu3Var.a(z);
                break;
            case 2:
                d24 d24Var = (d24) callback;
                if (z) {
                    d24Var.a1 = pm.H0();
                    ut6.e0(d24Var.g1).P(d24Var.a1, false);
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
                    h1a h1aVar = (h1a) callback;
                    h1aVar.c2 = true;
                    h66 h66Var = (h66) h1aVar.m1.getLayoutManager();
                    j66 j66Var = new j66(h1aVar.getContext(), 2);
                    j66Var.a = 1;
                    j66Var.p = (a.getCurrentActionBarHeight() + pm.m) - pm.M(1.0f);
                    h66Var.v0(j66Var);
                    break;
                }
                break;
        }
    }
}
