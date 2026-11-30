// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class li9 implements TextWatcher {
    public final /* synthetic */ mi9 a;

    public li9(mi9 mi9Var) {
        this.a = mi9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        mi9 mi9Var = this.a;
        if (mi9Var.d2 != null) {
            mi9Var.d2 = null;
            mi9Var.a2.i(xd6.M0(2131754044, null), true, true);
            jdc jdcVar = mi9Var.U1;
            if (jdcVar != null) {
                jdcVar.O(true);
            }
        }
        mi9Var.Z0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
