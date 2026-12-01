// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class jg5 implements TextWatcher {
    public final /* synthetic */ kg5 a;

    public jg5(kg5 kg5Var) {
        this.a = kg5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        kg5 kg5Var = this.a;
        ng5 ng5Var = kg5Var.h;
        if (kg5Var.c != 0) {
            ng5Var.getConnectionsManager().cancelRequest(kg5Var.c, true);
            kg5Var.c = 0;
        }
        oh4 oh4Var = kg5Var.d;
        if (oh4Var != null) {
            gl.r(oh4Var);
        }
        kg5Var.e = null;
        if (trim.isEmpty()) {
            ng5Var.h0(null);
            return;
        }
        oh4 oh4Var2 = new oh4(this, trim, (byte) 27);
        kg5Var.d = oh4Var2;
        gl.e3(oh4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
