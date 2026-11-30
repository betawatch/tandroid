// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class he5 implements TextWatcher {
    public final /* synthetic */ ie5 a;

    public he5(ie5 ie5Var) {
        this.a = ie5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        ie5 ie5Var = this.a;
        le5 le5Var = ie5Var.h;
        if (ie5Var.c != 0) {
            le5Var.getConnectionsManager().cancelRequest(ie5Var.c, true);
            ie5Var.c = 0;
        }
        pf4 pf4Var = ie5Var.d;
        if (pf4Var != null) {
            gl.r(pf4Var);
        }
        ie5Var.e = null;
        if (trim.isEmpty()) {
            le5Var.g0(null);
            return;
        }
        pf4 pf4Var2 = new pf4(this, trim, (byte) 27);
        ie5Var.d = pf4Var2;
        gl.e3(pf4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
