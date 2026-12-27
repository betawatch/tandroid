// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class jp5 implements TextWatcher {
    public final /* synthetic */ kp5 a;

    public jp5(kp5 kp5Var) {
        this.a = kp5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        kp5 kp5Var = this.a;
        np5 np5Var = kp5Var.h;
        if (kp5Var.c != 0) {
            np5Var.getConnectionsManager().cancelRequest(kp5Var.c, true);
            kp5Var.c = 0;
        }
        xe5 xe5Var = kp5Var.d;
        if (xe5Var != null) {
            an.r(xe5Var);
        }
        kp5Var.e = null;
        if (trim.isEmpty()) {
            np5Var.q0(null);
            return;
        }
        xe5 xe5Var2 = new xe5(this, trim, (byte) 10);
        kp5Var.d = xe5Var2;
        an.i3(xe5Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
