// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ic implements TextWatcher {
    public final /* synthetic */ kc a;

    public ic(kc kcVar) {
        this.a = kcVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        kc kcVar = this.a;
        kcVar.h2.setVisibility((editable == null || editable.length() == 0) ? 0 : 8);
        kcVar.d1(false);
        kcVar.e1();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
