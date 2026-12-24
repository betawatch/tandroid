// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class op9 implements TextWatcher {
    public final /* synthetic */ pp9 a;

    public op9(pp9 pp9Var) {
        this.a = pp9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        pp9 pp9Var = this.a;
        if (pp9Var.Z1 != null) {
            pp9Var.Z1 = null;
            pp9Var.W1.i(wi6.M0(2131754044, null), true, true);
            jmc jmcVar = pp9Var.Q1;
            if (jmcVar != null) {
                jmcVar.O(true);
            }
        }
        pp9Var.U0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
