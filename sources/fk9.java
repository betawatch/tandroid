// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class fk9 implements TextWatcher {
    public final /* synthetic */ gk9 a;

    public fk9(gk9 gk9Var) {
        this.a = gk9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        gk9 gk9Var = this.a;
        if (gk9Var.Z1 != null) {
            gk9Var.Z1 = null;
            gk9Var.W1.i(qf6.M0(2131754044, null), true, true);
            lfc lfcVar = gk9Var.Q1;
            if (lfcVar != null) {
                lfcVar.O(true);
            }
        }
        gk9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
