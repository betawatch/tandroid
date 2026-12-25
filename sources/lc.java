// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
