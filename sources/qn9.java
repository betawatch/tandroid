// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class qn9 implements TextWatcher {
    public final /* synthetic */ rn9 a;

    public qn9(rn9 rn9Var) {
        this.a = rn9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        rn9 rn9Var = this.a;
        if (rn9Var.Z1 != null) {
            rn9Var.Z1 = null;
            rn9Var.W1.i(ii6.M0(2131754044, null), true, true);
            tjc tjcVar = rn9Var.Q1;
            if (tjcVar != null) {
                tjcVar.O(true);
            }
        }
        rn9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
