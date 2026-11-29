// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cf5 implements TextWatcher {
    public final /* synthetic */ df5 a;

    public cf5(df5 df5Var) {
        this.a = df5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        df5 df5Var = this.a;
        gf5 gf5Var = df5Var.h;
        if (df5Var.c != 0) {
            gf5Var.getConnectionsManager().cancelRequest(df5Var.c, true);
            df5Var.c = 0;
        }
        vf4 vf4Var = df5Var.d;
        if (vf4Var != null) {
            hm.r(vf4Var);
        }
        df5Var.e = null;
        if (trim.isEmpty()) {
            gf5Var.i0(null);
            return;
        }
        vf4 vf4Var2 = new vf4(this, trim, (byte) 28);
        df5Var.d = vf4Var2;
        hm.d3(vf4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
