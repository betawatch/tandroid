// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class s23 implements TextWatcher {
    public final /* synthetic */ dx2 a;
    public final /* synthetic */ q23 b;

    public s23(dx2 dx2Var, q23 q23Var) {
        this.a = dx2Var;
        this.b = q23Var;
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
