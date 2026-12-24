// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class up5 implements TextWatcher {
    public final /* synthetic */ vp5 a;

    public up5(vp5 vp5Var) {
        this.a = vp5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        vp5 vp5Var = this.a;
        yp5 yp5Var = vp5Var.h;
        if (vp5Var.c != 0) {
            yp5Var.getConnectionsManager().cancelRequest(vp5Var.c, true);
            vp5Var.c = 0;
        }
        ef5 ef5Var = vp5Var.d;
        if (ef5Var != null) {
            cn.r(ef5Var);
        }
        vp5Var.e = null;
        if (trim.isEmpty()) {
            yp5Var.p0(null);
            return;
        }
        ef5 ef5Var2 = new ef5(this, trim, (byte) 10);
        vp5Var.d = ef5Var2;
        cn.h3(ef5Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
