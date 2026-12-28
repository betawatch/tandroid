// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n23 implements TextWatcher {
    public final /* synthetic */ yw2 a;
    public final /* synthetic */ l23 b;

    public n23(yw2 yw2Var, l23 l23Var) {
        this.a = yw2Var;
        this.b = l23Var;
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
