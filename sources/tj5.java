// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tj5 implements TextWatcher {
    public final /* synthetic */ uj5 a;

    public tj5(uj5 uj5Var) {
        this.a = uj5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        uj5 uj5Var = this.a;
        xj5 xj5Var = uj5Var.h;
        if (uj5Var.c != 0) {
            xj5Var.getConnectionsManager().cancelRequest(uj5Var.c, true);
            uj5Var.c = 0;
        }
        sj5 sj5Var = uj5Var.d;
        if (sj5Var != null) {
            bm.r(sj5Var);
        }
        uj5Var.e = null;
        if (trim.isEmpty()) {
            xj5Var.j0(null);
            return;
        }
        sj5 sj5Var2 = new sj5(this, trim, (byte) 1);
        uj5Var.d = sj5Var2;
        bm.g3(sj5Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
