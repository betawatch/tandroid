// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class mn9 implements TextWatcher {
    public final /* synthetic */ nn9 a;

    public mn9(nn9 nn9Var) {
        this.a = nn9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        nn9 nn9Var = this.a;
        if (nn9Var.Z1 != null) {
            nn9Var.Z1 = null;
            nn9Var.W1.i(fi6.M0(2131754044, null), true, true);
            kjc kjcVar = nn9Var.Q1;
            if (kjcVar != null) {
                kjcVar.O(true);
            }
        }
        nn9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
