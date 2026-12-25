// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class hv9 implements TextWatcher {
    public final /* synthetic */ iv9 a;

    public hv9(iv9 iv9Var) {
        this.a = iv9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        iv9 iv9Var = this.a;
        if (iv9Var.c2 != null) {
            iv9Var.c2 = null;
            iv9Var.Z1.i(uo6.M0(2131754012, null), true, true);
            jtc jtcVar = iv9Var.T1;
            if (jtcVar != null) {
                jtcVar.O(true);
            }
        }
        iv9Var.U0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
