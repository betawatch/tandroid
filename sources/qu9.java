// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class qu9 implements TextWatcher {
    public final /* synthetic */ ru9 a;

    public qu9(ru9 ru9Var) {
        this.a = ru9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ru9 ru9Var = this.a;
        if (ru9Var.c2 != null) {
            ru9Var.c2 = null;
            ru9Var.Z1.i(on6.M0(2131754044, null), true, true);
            ksc kscVar = ru9Var.T1;
            if (kscVar != null) {
                kscVar.O(true);
            }
        }
        ru9Var.T0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
