// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
