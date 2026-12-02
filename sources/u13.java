// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u13 implements TextWatcher {
    public final /* synthetic */ fw2 a;
    public final /* synthetic */ s13 b;

    public u13(fw2 fw2Var, s13 s13Var) {
        this.a = fw2Var;
        this.b = s13Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.a.run();
        this.b.run();
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
