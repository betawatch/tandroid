// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class no5 implements TextWatcher {
    public final /* synthetic */ oo5 a;

    public no5(oo5 oo5Var) {
        this.a = oo5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        oo5 oo5Var = this.a;
        ro5 ro5Var = oo5Var.h;
        if (oo5Var.c != 0) {
            ro5Var.getConnectionsManager().cancelRequest(oo5Var.c, true);
            oo5Var.c = 0;
        }
        dg5 dg5Var = oo5Var.d;
        if (dg5Var != null) {
            cm.r(dg5Var);
        }
        oo5Var.e = null;
        if (trim.isEmpty()) {
            ro5Var.p0(null);
            return;
        }
        dg5 dg5Var2 = new dg5(this, trim, (byte) 8);
        oo5Var.d = dg5Var2;
        cm.g3(dg5Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
