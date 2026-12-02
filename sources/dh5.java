// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dh5 implements TextWatcher {
    public final /* synthetic */ eh5 a;

    public dh5(eh5 eh5Var) {
        this.a = eh5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        eh5 eh5Var = this.a;
        hh5 hh5Var = eh5Var.h;
        if (eh5Var.c != 0) {
            hh5Var.getConnectionsManager().cancelRequest(eh5Var.c, true);
            eh5Var.c = 0;
        }
        ji4 ji4Var = eh5Var.d;
        if (ji4Var != null) {
            ol.r(ji4Var);
        }
        eh5Var.e = null;
        if (trim.isEmpty()) {
            hh5Var.i0(null);
            return;
        }
        ji4 ji4Var2 = new ji4(this, trim, (byte) 27);
        eh5Var.d = ji4Var2;
        ol.e3(ji4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
