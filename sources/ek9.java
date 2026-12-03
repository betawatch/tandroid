// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ek9 implements TextWatcher {
    public final /* synthetic */ fk9 a;

    public ek9(fk9 fk9Var) {
        this.a = fk9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        fk9 fk9Var = this.a;
        if (fk9Var.Z1 != null) {
            fk9Var.Z1 = null;
            fk9Var.W1.i(of6.M0(2131754044, null), true, true);
            kfc kfcVar = fk9Var.Q1;
            if (kfcVar != null) {
                kfcVar.O(true);
            }
        }
        fk9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
