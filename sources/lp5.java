// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class lp5 implements TextWatcher {
    public final /* synthetic */ mp5 a;

    public lp5(mp5 mp5Var) {
        this.a = mp5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        mp5 mp5Var = this.a;
        pp5 pp5Var = mp5Var.h;
        if (mp5Var.c != 0) {
            pp5Var.getConnectionsManager().cancelRequest(mp5Var.c, true);
            mp5Var.c = 0;
        }
        xe5 xe5Var = mp5Var.d;
        if (xe5Var != null) {
            an.r(xe5Var);
        }
        mp5Var.e = null;
        if (trim.isEmpty()) {
            pp5Var.q0(null);
            return;
        }
        xe5 xe5Var2 = new xe5(this, trim, (byte) 10);
        mp5Var.d = xe5Var2;
        an.i3(xe5Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
