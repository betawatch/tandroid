// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class sn9 implements TextWatcher {
    public final /* synthetic */ tn9 a;

    public sn9(tn9 tn9Var) {
        this.a = tn9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        tn9 tn9Var = this.a;
        if (tn9Var.Z1 != null) {
            tn9Var.Z1 = null;
            tn9Var.W1.i(ki6.M0(2131754044, null), true, true);
            vjc vjcVar = tn9Var.Q1;
            if (vjcVar != null) {
                vjcVar.O(true);
            }
        }
        tn9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
