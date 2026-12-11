// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v implements TextWatcher {
    public final /* synthetic */ b1 a;

    public v(b1 b1Var) {
        this.a = b1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        a1 a1Var;
        b1 b1Var = this.a;
        a1 a1Var2 = b1Var.p2;
        if ((a1Var2 != null ? a1Var2.getSelectedTab() : 0) == 1 && (a1Var = b1Var.q2) != null && (a1Var.getSelectedTone() instanceof u0)) {
            b1Var.V0();
            b1Var.p1();
            b1Var.o1(true);
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
