// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class pj9 implements TextWatcher {
    public final /* synthetic */ qj9 a;

    public pj9(qj9 qj9Var) {
        this.a = qj9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        qj9 qj9Var = this.a;
        if (qj9Var.Z1 != null) {
            qj9Var.Z1 = null;
            qj9Var.W1.i(ve6.M0(2131754044, null), true, true);
            oec oecVar = qj9Var.Q1;
            if (oecVar != null) {
                oecVar.O(true);
            }
        }
        qj9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
