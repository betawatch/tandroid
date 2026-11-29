// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class nh9 implements TextWatcher {
    public final /* synthetic */ oh9 a;

    public nh9(oh9 oh9Var) {
        this.a = oh9Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        oh9 oh9Var = this.a;
        if (oh9Var.d2 != null) {
            oh9Var.d2 = null;
            oh9Var.a2.i(nd6.M0(2131754020, null), true, true);
            ncc nccVar = oh9Var.U1;
            if (nccVar != null) {
                nccVar.O(true);
            }
        }
        oh9Var.Z0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
