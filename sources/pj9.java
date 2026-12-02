// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
            qj9Var.W1.i(ue6.M0(2131754044, null), true, true);
            qec qecVar = qj9Var.Q1;
            if (qecVar != null) {
                qecVar.O(true);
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
