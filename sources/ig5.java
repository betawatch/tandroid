// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ig5 implements TextWatcher {
    public final /* synthetic */ jg5 a;

    public ig5(jg5 jg5Var) {
        this.a = jg5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        jg5 jg5Var = this.a;
        mg5 mg5Var = jg5Var.h;
        if (jg5Var.c != 0) {
            mg5Var.getConnectionsManager().cancelRequest(jg5Var.c, true);
            jg5Var.c = 0;
        }
        nh4 nh4Var = jg5Var.d;
        if (nh4Var != null) {
            gl.r(nh4Var);
        }
        jg5Var.e = null;
        if (trim.isEmpty()) {
            mg5Var.i0(null);
            return;
        }
        nh4 nh4Var2 = new nh4(this, trim, (byte) 27);
        jg5Var.d = nh4Var2;
        gl.e3(nh4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
