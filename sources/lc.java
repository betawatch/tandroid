// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lc implements TextWatcher {
    public final /* synthetic */ nc a;

    public lc(nc ncVar) {
        this.a = ncVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        nc ncVar = this.a;
        ncVar.g2.setVisibility((editable == null || editable.length() == 0) ? 0 : 8);
        ncVar.Y0(false);
        ncVar.Z0();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
