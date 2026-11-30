// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class lf5 implements TextWatcher {
    public final /* synthetic */ mf5 a;

    public lf5(mf5 mf5Var) {
        this.a = mf5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        mf5 mf5Var = this.a;
        pf5 pf5Var = mf5Var.h;
        if (mf5Var.c != 0) {
            pf5Var.getConnectionsManager().cancelRequest(mf5Var.c, true);
            mf5Var.c = 0;
        }
        vf4 vf4Var = mf5Var.d;
        if (vf4Var != null) {
            hl.r(vf4Var);
        }
        mf5Var.e = null;
        if (trim.isEmpty()) {
            pf5Var.h0(null);
            return;
        }
        vf4 vf4Var2 = new vf4(this, trim, (byte) 28);
        mf5Var.d = vf4Var2;
        hl.e3(vf4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
