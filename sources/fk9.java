// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
            gk9Var.W1.i(pf6.M0(2131754044, null), true, true);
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
