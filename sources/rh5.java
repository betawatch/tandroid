// default package

import android.text.Editable;
import android.text.TextWatcher;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class rh5 implements TextWatcher {
    public final /* synthetic */ sh5 a;

    public rh5(sh5 sh5Var) {
        this.a = sh5Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String trim = editable.toString().trim();
        sh5 sh5Var = this.a;
        wh5 wh5Var = sh5Var.h;
        if (sh5Var.c != 0) {
            wh5Var.getConnectionsManager().cancelRequest(sh5Var.c, true);
            sh5Var.c = 0;
        }
        zh4 zh4Var = sh5Var.d;
        if (zh4Var != null) {
            ul.r(zh4Var);
        }
        sh5Var.e = null;
        if (trim.isEmpty()) {
            wh5Var.i0(null);
            return;
        }
        zh4 zh4Var2 = new zh4(this, trim, (byte) 29);
        sh5Var.d = zh4Var2;
        ul.f3(zh4Var2, 300L);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
