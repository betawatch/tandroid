// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qm9 implements TextWatcher {
    public final /* synthetic */ rm9 a;

    public qm9(rm9 rm9Var) {
        this.a = rm9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        rm9 rm9Var = this.a;
        if (rm9Var.Z1 != null) {
            rm9Var.Z1 = null;
            rm9Var.W1.i(kh6.M0(2131754044, null), true, true);
            bic bicVar = rm9Var.Q1;
            if (bicVar != null) {
                bicVar.O(true);
            }
        }
        rm9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
