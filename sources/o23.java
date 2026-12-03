// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class o23 implements TextWatcher {
    public final /* synthetic */ zw2 a;
    public final /* synthetic */ m23 b;

    public o23(zw2 zw2Var, m23 m23Var) {
        this.a = zw2Var;
        this.b = m23Var;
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
